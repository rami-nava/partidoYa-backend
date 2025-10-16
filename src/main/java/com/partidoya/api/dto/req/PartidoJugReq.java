package com.partidoya.api.dto.req;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.FetchType;
import lombok.Data;

import java.util.List;

@Data
public class PartidoJugReq extends PartidoReq{
    private Integer jugadoresFaltantes;
    private List<String> posicionesFaltantes;
    //private List<Participacion> jugadores;
}
