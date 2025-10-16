package com.partidoya.api.service;

import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoEquiRes;
import com.partidoya.api.dto.res.PartidoJugRes;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.mapper.PartidoMapper;
import com.partidoya.api.repository.PartidoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
@RequiredArgsConstructor
public class PartidoService {
    private final PartidoRepo partidoRepo;
    private final PartidoMapper partidoMapper;

    public PartidoRes create(PartidoReq partidoReq) {
        return partidoMapper.toRes(partidoRepo.save(partidoMapper.toEntity(partidoReq)));
    }

    public List<PartidoJugRes> getPartidosJug() {
        return partidoRepo.findAll().stream().map(partidoMapper::toRes)
                .filter(p->"jugadores".equals(p.getTipo()))
                .map(p->((PartidoJugRes) p))
                .toList();
    }

    public List<PartidoEquiRes> getPartidosEqui() {
        return partidoRepo.findAll().stream().map(partidoMapper::toRes)
                .filter(p->"equipo".equals(p.getTipo()))
                .map(p->((PartidoEquiRes) p))
                .toList();
    }
}
