package com.partidoya.api.repository;

import com.partidoya.api.model.Cancha;
import com.partidoya.api.model.Partido;
import com.partidoya.api.model.PartidoEquipo;
import com.partidoya.api.model.PartidoJugadores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public interface PartidoRepo extends JpaRepository<Partido, Integer>{
    @Query("""
    SELECT p 
    FROM PartidoJugadores p 
    WHERE p.organizador.id != :user
      AND p.jugadoresFaltantes > 0 
      AND NOT EXISTS (
        SELECT 1 
        FROM Participacion pa 
        WHERE pa.partido.id = p.id
          AND pa.usuario.id = :user
      )
      AND (p.fecha > :fecha OR (p.fecha = :fecha AND p.horario > :horario))
    ORDER BY p.fecha ASC, p.horario ASC
""")

    List<PartidoJugadores> findPartidosJugadores(@Param("fecha") LocalDate fecha, @Param("horario") LocalTime horario, Long user);
    //DEVUELVE PARTIDOS QUE NO HAYAN VENCIDO Y QUE NO HAYAN SIDO CREADOS POR EL USUARIO ORDENADOS POR FECHA Y HORA


    @Query("""
    SELECT p from PartidoEquipo p 
    WHERE p.organizador.id != :user
    AND p.representante IS NULL   
    AND (p.fecha > :fecha OR (p.fecha = :fecha AND p.horario > :horario))
    ORDER BY p.fecha ASC, p.horario ASC
""")

    List<PartidoEquipo> findPartidosEquipo(@Param("fecha") LocalDate fecha, @Param("horario") LocalTime horario, Long user);

    @Query("""
    SELECT p from Partido p 
    LEFT JOIN Participacion pa ON pa.partido.id = p.id
    WHERE p.organizador.id != :user
      AND ((TYPE(p) = PartidoEquipo AND p.representante.id = :user)
      OR (TYPE(p) = PartidoJugadores AND pa.usuario.id = :user))
      AND (p.fecha > :fecha OR (p.fecha = :fecha AND p.horario > :horario))
    ORDER BY p.fecha ASC, p.horario ASC
""")

    List<Partido> findMisPartidosComoJugador(@Param("fecha") LocalDate fecha, @Param("horario") LocalTime horario, Long user);

    @Query("""
    SELECT p from Partido p
    WHERE p.organizador.id = :user
    AND (p.fecha > :fecha OR (p.fecha = :fecha AND p.horario > :horario))
    ORDER BY p.fecha ASC, p.horario ASC
""")

    List<Partido> findMisPartidosComoOrganizador(@Param("fecha") LocalDate fecha, @Param("horario") LocalTime horario, Long user);
}
