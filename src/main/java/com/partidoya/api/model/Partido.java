package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@Data
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="tipo_partido")
@Entity
public abstract class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private LocalDate fecha;
    private String dia;
    private LocalTime horario;
    private Integer duracion;
    private String formato;
    @ManyToOne
    @JoinColumn(name="cancha_id")
    private Cancha cancha;
    private String barrio;
    @ManyToOne
    @JoinColumn(name="organizador_id")
    private Usuario organizador;
    @OneToMany(mappedBy = "partido", cascade = CascadeType.ALL)
    private List<Descarte> descartes;
}
