package com.partidoya.api.dto.req;

import com.partidoya.api.model.Cancha;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
public class PartidoReq {
    private String tipo;
    private LocalDate fecha;
    private String dia;
    private LocalTime horario;
    private Integer duracion;
    private String formato;
    private Cancha cancha;
    private String barrio;
    private Integer jugadoresFaltantes;
    private List<String> posicionesFaltantes;
    private Integer reputacionMinima;
    private String seriedad;
}
