package com.partidoya.api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.partidoya.api.dto.req.BarrioReq;
import com.partidoya.api.dto.res.BarrioRes;
import com.partidoya.api.mapper.BarrioMapper;
import com.partidoya.api.model.Barrio;
import com.partidoya.api.repository.BarrioRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BarrioService {
    private final BarrioRepo barrioRepo;
    private final BarrioMapper barrioMapper;

    public BarrioRes create(BarrioReq barrio) {
        return barrioMapper.toRes(barrioRepo.save(barrioMapper.toEntity(barrio)));
    }

    public List<BarrioRes> getBarrios() {
        return barrioRepo.findAllByOrderByNombreAsc().stream().map(barrioMapper::toRes).toList();
    }

}
