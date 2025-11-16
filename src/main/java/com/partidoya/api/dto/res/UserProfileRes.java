package com.partidoya.api.dto.res;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.partidoya.api.model.PlayStyle;
import com.partidoya.api.model.Position;

import lombok.Data;

@Data
public class UserProfileRes {
    private Long id;
    private String name;
    private String surname;
    private String userIdentifier;
    private String location;
    //private String playStyle;
    private String preferedPosition;
    private String description;
    private Integer reputation;
    private Integer toPlayMatches;
    private Integer playedMatches;
    private Integer canceledMatches;
    private String celular;
}
