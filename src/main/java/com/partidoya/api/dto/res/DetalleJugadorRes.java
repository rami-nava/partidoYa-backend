package com.partidoya.api.dto.res;

import com.partidoya.api.model.Usuario;
import lombok.Data;

@Data
public class DetalleJugadorRes {

    private String name;
    private String surname;
    private String celular;
    private Integer reputacion;
    private String playStyle;
    private String preferedPosition;

    public DetalleJugadorRes(Usuario usuario){
        this.name = usuario.getName();
        this.surname = usuario.getSurname();
        this.celular = usuario.getCelular();
        this.reputacion = usuario.calcularReputacion();
        this.playStyle = usuario.getPlayStyle();
        this.preferedPosition = usuario.getPreferedPosition();
    }
}
