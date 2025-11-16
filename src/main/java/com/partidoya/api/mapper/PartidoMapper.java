package com.partidoya.api.mapper;

import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.dto.res.DetalleJugadorRes;
import com.partidoya.api.model.Partido;
import com.partidoya.api.model.PartidoEquipo;
import com.partidoya.api.model.PartidoJugadores;
import org.mapstruct.Mapper;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PartidoMapper {

   default PartidoRes toRes(Partido partido) {
            PartidoRes pr = new PartidoRes();

            pr.setId(partido.getId());
            pr.setFecha(partido.getFecha());
            pr.setDia(partido.getDia());
            pr.setHorario(partido.getHorario());
            pr.setDuracion(partido.getDuracion());
            pr.setFormato(partido.getFormato());
            pr.setCancha(partido.getCancha());
            pr.setBarrio(partido.getBarrio());
            pr.setPuedeCancelar(partido.puedeCancelar());
            pr.setReputacionMinima(partido.getReputacionMinima());
            pr.setSeriedad(partido.getSeriedad());

            if (partido instanceof PartidoJugadores) {
                pr.setTipo("jugadores");
                pr.setJugadoresFaltantes(((PartidoJugadores) partido).getJugadoresFaltantes());
                pr.setPosicionesFaltantes(((PartidoJugadores) partido).getPosicionesFaltantes());
            } else if (partido instanceof PartidoEquipo) {
                pr.setTipo("equipo");
                pr.setHayRepresentante(((PartidoEquipo) partido).getRepresentante() != null);
            } else {
                throw new IllegalArgumentException("Tipo de partido desconocido");
            }

            return pr;
    }

    default PartidoRes toResAsOrganizer(Partido partido) {
            PartidoRes pr = new PartidoRes();

            pr.setId(partido.getId());
            pr.setFecha(partido.getFecha());
            pr.setDia(partido.getDia());
            pr.setHorario(partido.getHorario());
            pr.setDuracion(partido.getDuracion());
            pr.setFormato(partido.getFormato());
            pr.setCancha(partido.getCancha());
            pr.setBarrio(partido.getBarrio());
            pr.setPuedeCancelar(partido.puedeCancelar());
            pr.setReputacionMinima(partido.getReputacionMinima());
            pr.setSeriedad(partido.getSeriedad());

            if (partido instanceof PartidoJugadores) {
                pr.setTipo("jugadores");
                pr.setJugadoresFaltantes(((PartidoJugadores) partido).getJugadoresFaltantes());
                pr.setPosicionesFaltantes(((PartidoJugadores) partido).getPosicionesFaltantes());
                if (((PartidoJugadores) partido).getJugadores() != null) {
                    List<DetalleJugadorRes> detalleJugadores = new ArrayList<>();
                    ((PartidoJugadores) partido).getJugadores().forEach(participacion -> {
                        detalleJugadores.add(new DetalleJugadorRes(participacion.getUsuario(), participacion.getPosicion()));
                    });
                    pr.setDetalleJugadores(detalleJugadores);
                }
            } else if (partido instanceof PartidoEquipo) {
                pr.setTipo("equipo");
                pr.setHayRepresentante(((PartidoEquipo) partido).getRepresentante() != null);
                if (((PartidoEquipo) partido).getRepresentante() != null) {
                    List<DetalleJugadorRes> detalleJugadores = new ArrayList<>();
                    DetalleJugadorRes representante = new DetalleJugadorRes(((PartidoEquipo) partido).getRepresentante(), "");
                    detalleJugadores.add(representante);
                    pr.setDetalleJugadores(detalleJugadores);
                }
            } else {
                throw new IllegalArgumentException("Tipo de partido desconocido");
            }

            return pr;
    }


   default Partido toEntity(PartidoReq partidoReq) {
        if (partidoReq.getTipo().equals("jugadores")) {
            PartidoJugadores pj = new PartidoJugadores();
            pj.setFecha(partidoReq.getFecha());
            pj.setDia(partidoReq.getDia());
            pj.setHorario(partidoReq.getHorario());
            pj.setDuracion(partidoReq.getDuracion());
            pj.setFormato(partidoReq.getFormato());
            pj.setCancha(partidoReq.getCancha());
            pj.setBarrio(partidoReq.getBarrio());
            pj.setJugadoresFaltantes(partidoReq.getJugadoresFaltantes());
            pj.setPosicionesFaltantes(partidoReq.getPosicionesFaltantes());
            pj.setReputacionMinima(partidoReq.getReputacionMinima());
            pj.setSeriedad(partidoReq.getSeriedad());
            return pj;
        } else if (partidoReq.getTipo().equals("equipo")) {
            PartidoEquipo pe = new PartidoEquipo();
            pe.setFecha(partidoReq.getFecha());
            pe.setDia(partidoReq.getDia());
            pe.setHorario(partidoReq.getHorario());
            pe.setDuracion(partidoReq.getDuracion());
            pe.setFormato(partidoReq.getFormato());
            pe.setCancha(partidoReq.getCancha());
            pe.setBarrio(partidoReq.getBarrio());
            pe.setReputacionMinima(partidoReq.getReputacionMinima());
            pe.setSeriedad(partidoReq.getSeriedad());
            return pe;
        } else {
            throw new IllegalArgumentException("Tipo de partido desconocido");
        }
    }
}
