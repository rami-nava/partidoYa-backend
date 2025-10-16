package com.partidoya.api.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import lombok.Data;

import java.util.List;

@Entity
@Data
@DiscriminatorValue("Jugadores")
public class PartidoJugadores extends Partido{
    private Integer jugadoresFaltantes;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> posicionesFaltantes;
    //private List<Participacion> jugadores;
}
