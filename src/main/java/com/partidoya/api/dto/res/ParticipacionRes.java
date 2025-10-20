package com.partidoya.api.dto.res;

import com.partidoya.api.model.Usuario;
import lombok.Data;

@Data
public class ParticipacionRes {

    private String posicion;
    private Integer partidoId;


    public ParticipacionRes(Integer partidoId, String posicion){
        this.posicion = posicion;
        this.partidoId = partidoId;
    }
}
