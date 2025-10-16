package com.partidoya.api.dto.req;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.partidoya.api.model.Cancha;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "tipo"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PartidoJugReq.class, name = "jugadores"),
        @JsonSubTypes.Type(value = PartidoEquiReq.class, name = "equipo")
})
public abstract class PartidoReq {
    private String tipo;
    private LocalDate fecha;
    private String dia;
    private LocalTime horario;
    private Integer duracion;
    private String formato;
    private Cancha cancha;
    private String barrio;
}
