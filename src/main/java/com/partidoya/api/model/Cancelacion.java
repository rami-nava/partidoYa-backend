package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cancelacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Usuario usuario;
    @ManyToOne
    @JoinColumn(name = "partido_id")
    private Partido partido;

}
