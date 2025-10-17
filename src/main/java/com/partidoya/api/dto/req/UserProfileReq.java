package com.partidoya.api.dto.req;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

import lombok.Data;

@Data
public class UserProfileReq {
    private String name;
    private String surname;
    private String location;
    private String description;
}
