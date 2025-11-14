package com.partidoya.api.dto.req;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.partidoya.api.model.PlayStyle;
import com.partidoya.api.model.Position;

import lombok.Data;

@Data
public class UserProfileReq {

    @Schema(example = "john")
    private String name;

    @Schema(example = "doe")
    private String surname;

    @Schema(example = "@johnDueCABJ")
    private String userIdentifier;

    @Schema(example = "1")
    private Long location;

    @Schema(example = "COMPETITIVO")
    private PlayStyle playStyle;

    @Schema(example = "Enganche")
    private Position preferedPosition;

    @Schema(example = "Casi llego a las inferiores de velez")
    private String description;

    @Schema(example = "11-1234-5678")
    private String celular;
}
