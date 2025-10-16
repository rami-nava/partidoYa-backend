package com.partidoya.api.dto.res;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.FetchType;
import lombok.Data;

import java.util.List;

@Data
public class PartidoJugRes extends PartidoRes{
    private Integer jugadoresFaltantes;
    private List<String> posicionesFaltantes;
    //private List<Participacion> jugadores;
}
