package com.partidoya.api.service;

import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoEquiRes;
import com.partidoya.api.dto.res.PartidoJugRes;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.mapper.PartidoMapper;
import com.partidoya.api.model.*;
import com.partidoya.api.repository.ParticipacionRepo;
import com.partidoya.api.repository.PartidoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PartidoService {
    private final PartidoRepo partidoRepo;
    private final PartidoMapper partidoMapper;
    private final ParticipacionRepo participacionRepo;

    public PartidoRes create(PartidoReq partidoReq) {
        return partidoMapper.toRes(partidoRepo.save(partidoMapper.toEntity(partidoReq)));
    }

    public List<PartidoJugRes> getPartidosJug(Usuario user) {
        List<PartidoJugadores> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoJugadores)
                .map(p -> (PartidoJugadores) p)
                .filter(pj -> pj.getJugadoresFaltantes() > 0 && pj.getJugadores().stream().noneMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).map(p->((PartidoJugRes) p)).toList();
    }

    public List<PartidoEquiRes> getPartidosEqui() {
        List<PartidoEquipo> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoEquipo)
                .map(p -> (PartidoEquipo) p)
                .filter(pe -> pe.getRepresentante() == null)
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).map(p->((PartidoEquiRes) p)).toList();
    }

    public List<PartidoJugRes> getUserPlayerMatches(Usuario user){
        List<PartidoJugadores> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoJugadores)
                .map(p -> (PartidoJugadores) p)
                .filter(pj -> pj.getJugadores().stream().anyMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).map(p->((PartidoJugRes) p)).toList();
    }
    public List<PartidoEquiRes> getUserTeamMatches(Usuario user){
        List<PartidoEquipo> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoEquipo)
                .map(p -> (PartidoEquipo) p)
                .filter(pe -> pe.getRepresentante() != null && pe.getRepresentante().getId().equals(user.getId()))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).map(p->((PartidoEquiRes) p)).toList();
    }

    public void newPlayer(String posicion, Usuario user, Integer partidoId){
        PartidoJugadores partido = (PartidoJugadores) partidoRepo.findById(partidoId).
                                    orElseThrow(() -> new IllegalArgumentException("Match with id: " + partidoId + " not found"));

        Participacion participacion = new Participacion();
        participacion.setUsuario(user);
        participacion.setPosicion(posicion);
        participacion.setPartido(partido);

        participacionRepo.save(participacion);

        if(partido.getJugadoresFaltantes() == 1){
            partido.setJugadoresFaltantes(0);
        }else{
            partido.setJugadoresFaltantes(partido.getJugadoresFaltantes() - 1);
        }

        partido.setPosicionesFaltantes(partido.getPosicionesFaltantes().stream().filter(pos -> pos != posicion).collect(Collectors.toList()));

        partidoRepo.save(partido);
    }

    public void newTeam(Usuario user, Integer partidoId) {
        PartidoEquipo partido = (PartidoEquipo) partidoRepo.findById(partidoId).
                orElseThrow(() -> new IllegalArgumentException("Match with id: " + partidoId + " not found"));

        partido.setRepresentante(user);
        partidoRepo.save(partido);
    }

}
