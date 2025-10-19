package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@DiscriminatorValue("Jugadores")
public class PartidoJugadores extends Partido{
    private Integer jugadoresFaltantes;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> posicionesFaltantes;
    @OneToMany(mappedBy = "partido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participacion> jugadores;
}
