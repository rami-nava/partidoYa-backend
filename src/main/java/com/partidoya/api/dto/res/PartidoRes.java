package com.partidoya.api.dto.res;

import com.partidoya.api.model.Cancha;
import com.partidoya.api.model.Usuario;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class PartidoRes {
    private Integer id;
    private String tipo;
    private LocalDate fecha;
    private String dia;
    private LocalTime horario;
    private Integer duracion;
    private String formato;
    private Cancha cancha;
    private String barrio;
    private Boolean puedeCancelar;
    private Boolean hayRepresentante;
    private Integer jugadoresFaltantes;
    private List<String> posicionesFaltantes;
    private Integer reputacionMinima;
    private List<DetalleJugadorRes> detalleJugadores;
    private String seriedad;
}
