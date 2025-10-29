package com.partidoya.api.service;

import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.mapper.PartidoMapper;
import com.partidoya.api.model.*;
import com.partidoya.api.repository.DescarteRepo;
import com.partidoya.api.repository.ParticipacionRepo;
import com.partidoya.api.repository.PartidoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PartidoService {
    private final PartidoRepo partidoRepo;
    private final PartidoMapper partidoMapper;
    private final ParticipacionRepo participacionRepo;
    private final DescarteRepo descarteRepo;

    public PartidoRes create(PartidoReq partidoReq, Usuario user) {
        Partido partido = partidoMapper.toEntity(partidoReq);
        partido.setOrganizador(user);
        partidoRepo.save(partido);
        return partidoMapper.toRes(partido);
    }

    public List<PartidoRes> getPartidosJug(Usuario user) {
        List<PartidoJugadores> partidos = partidoRepo.findPartidosJugadores(LocalDate.now(), LocalTime.now(),user.getId()).stream()
                .filter(pj -> pj.getJugadoresFaltantes() > 0 && pj.getJugadores().stream().noneMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .filter(pj -> pj.getDescartes().stream().noneMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }

    public List<PartidoRes> getPartidosEqui(Usuario user) {
        List<PartidoEquipo> partidos = partidoRepo.findPartidosEquipo(LocalDate.now(), LocalTime.now(),user.getId()).stream.filter(pe -> pe.getDescartes().stream().noneMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }

    public List<PartidoRes> getUserMatchesAsPlayer(Usuario user){
        List<Partido> partidos =  partidoRepo.findMisPartidosComoJugador(LocalDate.now(), LocalTime.now(),user.getId());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }

    public List<PartidoRes> getUserMatchesAsOrganizer(Usuario user){
        List<Partido> partidos =  partidoRepo.findMisPartidosComoOrganizador(LocalDate.now(), LocalTime.now(),user.getId());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }

    public List<PartidoRes> getUserPlayerMatches(Usuario user){
        List<PartidoJugadores> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoJugadores)
                .map(p -> (PartidoJugadores) p)
                .filter(pj -> pj.getJugadores().stream().anyMatch(j -> j.getUsuario().getId().equals(user.getId())))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }
    public List<PartidoRes> getUserTeamMatchesr(Usuario user){
        List<PartidoEquipo> partidos = partidoRepo.findAll().stream()
                .filter(p -> p instanceof PartidoEquipo)
                .map(p -> (PartidoEquipo) p)
                .filter(pe -> pe.getRepresentante() != null && pe.getRepresentante().getId().equals(user.getId()))
                .collect(Collectors.toList());

        return partidos.stream().map(partidoMapper::toRes).toList();
    }


    public void newPlayer(String posicion, Usuario user, Integer partidoId){
        PartidoJugadores partido = (PartidoJugadores) partidoRepo.findById(partidoId).
                                    orElseThrow(() -> new IllegalArgumentException("Match with id: " + partidoId + " not found"));

        Participacion participacion = new Participacion();
        participacion.setUsuario(user);
        participacion.setPosicion(posicion);
        participacion.setPartido(partido);

        participacionRepo.save(participacion);


        partido.setJugadoresFaltantes(partido.getJugadoresFaltantes() - 1);

        partido.getPosicionesFaltantes().remove(posicion); //Elimina solo una instancia de esa posicion

        if(partido.getJugadoresFaltantes() == 0){
            for(String pos : partido.getPosicionesFaltantes()) {
                partido.getJugadores().stream().filter(p -> p.getPosicion().equals("COMODÍN")).collect(Collectors.toList()).get(0).setPosicion(partido.getPosicionesFaltantes().get(0));
            }

            partido.setPosicionesFaltantes(Collections.emptyList());
        }



        partidoRepo.save(partido);
    }

    public void newTeam(Usuario user, Integer partidoId) {
        PartidoEquipo partido = (PartidoEquipo) partidoRepo.findById(partidoId).
                orElseThrow(() -> new IllegalArgumentException("Match with id: " + partidoId + " not found"));

        partido.setRepresentante(user);
        partidoRepo.save(partido);
    }

    public void leaveMatch(Usuario user, Integer idPartido){
        Partido partido = partidoRepo.findById(idPartido).
                orElseThrow(() -> new IllegalArgumentException("Match with id: " + idPartido + " not found"));



        if(partido instanceof PartidoJugadores){

            Optional<Participacion> participacionOptional = ((PartidoJugadores) partido)
                            .getJugadores()
                            .stream()
                            .filter(j-> j.getUsuario().getId().equals(user.getId()))
                            .findFirst();


            Participacion participacion = participacionOptional
                    .orElseThrow(() -> new IllegalArgumentException("User participation in match with id: " + idPartido + " not found"));



            ((PartidoJugadores) partido).setJugadores(((PartidoJugadores) partido)
                    .getJugadores()
                    .stream()
                    .filter(j->!j.getUsuario().getId().equals(user.getId()))
                    .collect(Collectors.toList()));


            ((PartidoJugadores) partido).setJugadoresFaltantes(((PartidoJugadores) partido).getJugadoresFaltantes() + 1);



            if(!participacion.getPosicion().equals("COMODÍN"))
                ((PartidoJugadores) partido).getPosicionesFaltantes().add(participacion.getPosicion());


            participacionRepo.delete(participacion);
            partidoRepo.save(partido);

        }else if(partido instanceof PartidoEquipo){
            ((PartidoEquipo) partido).setRepresentante(null);
            partidoRepo.save(partido);
        }

    }

    public void suspendMatch(Usuario user, Integer idPartido){
        Partido partido = partidoRepo.findById(idPartido).
                orElseThrow(() -> new IllegalArgumentException("Match with id: " + idPartido + " not found"));

        if(partido instanceof PartidoJugadores)
            participacionRepo.deleteAll(((PartidoJugadores) partido).getJugadores());

        partidoRepo.delete(partido);

    }

    public void discardMatch(Usuario user, Integer idPartido){
        Partido partido = partidoRepo.findById(idPartido).
                orElseThrow(() -> new IllegalArgumentException("Match with id: " + idPartido + " not found"));

        Descarte descarte = new Descarte();
        descarte.setUsuario(user);
        descarte.setPartido(partido);

        descarteRepo.save(descarte);
    }
}
