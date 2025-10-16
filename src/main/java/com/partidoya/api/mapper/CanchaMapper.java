package com.partidoya.api.mapper;

import com.partidoya.api.dto.req.CanchaReq;
import com.partidoya.api.dto.res.CanchaRes;
import com.partidoya.api.model.Cancha;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CanchaMapper {

    CanchaRes toRes(Cancha cancha);
    Cancha toEntity(CanchaReq cancha);
}
