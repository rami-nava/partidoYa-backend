package com.partidoya.api.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Data;

import java.util.List;

@Entity
@Data
@DiscriminatorValue("Equipo")
public class PartidoEquipo extends Partido{
    //private Usuario representante;
}
