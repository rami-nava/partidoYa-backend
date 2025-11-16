package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;
import java.time.temporal.ChronoUnit;


@Data
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="tipo_partido")
@Entity
public abstract class Partido {
    public static final Integer HORAS_MINIMA_CANCELACION = 2;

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
    private Integer reputacionMinima;
    @ManyToOne
    @JoinColumn(name="organizador_id")
    private Usuario organizador;
    @OneToMany(mappedBy = "partido", cascade = CascadeType.ALL)
    private List<Descarte> descartes;
    private String seriedad;

    protected abstract Boolean estaCompleto();

    public Boolean estaJugado() {
        return this.getFechaHorario().isBefore(LocalDateTime.now()) && this.estaCompleto();
    }

    private LocalDateTime getFechaHorario() {
        return LocalDateTime.of(this.fecha, this.horario);
    }

    public Boolean puedeCancelar() {
        long horasHastaPartido = ChronoUnit.HOURS.between(LocalDateTime.now(), this.getFechaHorario());

        return this.enHorario() && horasHastaPartido >= HORAS_MINIMA_CANCELACION;
    }

    public Boolean enHorario() {
        return this.getFechaHorario().isAfter(LocalDateTime.now());
    }

    public Integer getReputacionMinima() {
        return (this.reputacionMinima != null) ? this.reputacionMinima : 0;
    }
}
