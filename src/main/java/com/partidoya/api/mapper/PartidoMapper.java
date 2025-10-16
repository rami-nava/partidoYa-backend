package com.partidoya.api.mapper;

import com.partidoya.api.dto.req.PartidoEquiReq;
import com.partidoya.api.dto.req.PartidoJugReq;
import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoEquiRes;
import com.partidoya.api.dto.res.PartidoJugRes;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.model.Partido;
import com.partidoya.api.model.PartidoEquipo;
import com.partidoya.api.model.PartidoJugadores;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PartidoMapper {

   default PartidoRes toRes(Partido partido) {
        if (partido instanceof PartidoJugadores) {
            PartidoJugRes pj = new PartidoJugRes();

            pj.setId(partido.getId());
            pj.setFecha(partido.getFecha());
            pj.setDia(partido.getDia());
            pj.setHorario(partido.getHorario());
            pj.setDuracion(partido.getDuracion());
            pj.setFormato(partido.getFormato());
            pj.setCancha(partido.getCancha());
            pj.setBarrio(partido.getBarrio());
            pj.setTipo("jugadores");
            pj.setJugadoresFaltantes(((PartidoJugadores) partido).getJugadoresFaltantes());
            pj.setPosicionesFaltantes(((PartidoJugadores) partido).getPosicionesFaltantes());
            return pj;
        } else if (partido instanceof PartidoEquipo) {
            PartidoEquiRes pe = new PartidoEquiRes();

            pe.setId(partido.getId());
            pe.setFecha(partido.getFecha());
            pe.setDia(partido.getDia());
            pe.setHorario(partido.getHorario());
            pe.setDuracion(partido.getDuracion());
            pe.setFormato(partido.getFormato());
            pe.setCancha(partido.getCancha());
            pe.setBarrio(partido.getBarrio());
            pe.setTipo("equipo");
            return pe;
        } else {
            throw new IllegalArgumentException("Tipo de partido desconocido");
        }
    }


   default Partido toEntity(PartidoReq partidoReq) {
        if (partidoReq instanceof PartidoJugReq) {
            PartidoJugadores pj = new PartidoJugadores();
            pj.setFecha(partidoReq.getFecha());
            pj.setDia(partidoReq.getDia());
            pj.setHorario(partidoReq.getHorario());
            pj.setDuracion(partidoReq.getDuracion());
            pj.setFormato(partidoReq.getFormato());
            pj.setCancha(partidoReq.getCancha());
            pj.setBarrio(partidoReq.getBarrio());
            pj.setJugadoresFaltantes(((PartidoJugReq) partidoReq).getJugadoresFaltantes());
            pj.setPosicionesFaltantes(((PartidoJugReq) partidoReq).getPosicionesFaltantes());
            return pj;
        } else if (partidoReq instanceof PartidoEquiReq) {
            PartidoEquipo pe = new PartidoEquipo();
            pe.setFecha(partidoReq.getFecha());
            pe.setDia(partidoReq.getDia());
            pe.setHorario(partidoReq.getHorario());
            pe.setDuracion(partidoReq.getDuracion());
            pe.setFormato(partidoReq.getFormato());
            pe.setCancha(partidoReq.getCancha());
            pe.setBarrio(partidoReq.getBarrio());
            //TODO representante
            return pe;
        } else {
            throw new IllegalArgumentException("Tipo de partido desconocido");
        }
    }
}
