package com.partidoya.api.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.util.List;

@Entity
@Data
@DiscriminatorValue("Equipo")
public class PartidoEquipo extends Partido{
    @ManyToOne
    @JoinColumn(name="representante_id")
    private Usuario representante;

    protected Boolean estaCompleto() {
        return this.representante != null;
    }
}
