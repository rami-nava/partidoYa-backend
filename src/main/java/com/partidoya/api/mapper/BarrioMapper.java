package com.partidoya.api.mapper;

import org.mapstruct.Mapper;

import com.partidoya.api.dto.req.BarrioReq;
import com.partidoya.api.dto.res.BarrioRes;
import com.partidoya.api.model.Barrio;

@Mapper(componentModel = "spring")
public interface BarrioMapper {

    BarrioRes toRes(Barrio barrio);

    Barrio toEntity(BarrioReq barrio);

}
