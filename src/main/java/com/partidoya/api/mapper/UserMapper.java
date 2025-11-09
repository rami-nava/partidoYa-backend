package com.partidoya.api.mapper;

import org.mapstruct.Mapper;

import com.partidoya.api.dto.res.UserProfileRes;
import com.partidoya.api.dto.req.UserProfileReq;
import com.partidoya.api.model.Usuario;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserProfileRes toUserProfileRes(Usuario user);
    /*
     * {
     * 
     * UserProfileRes profile = new UserProfileRes();
     * 
     * profile.setName(user.getName());
     * profile.setSurname(user.getSurname());
     * profile.setLocation(user.getLocation());
     * profile.setDescription(user.getDescription());
     * 
     * return profile;
     * }
     */

    default void update(UserProfileReq userProfileReq, Usuario usuario) {
        if (userProfileReq.getName() != null)
            usuario.setName(userProfileReq.getName());
        if (userProfileReq.getSurname() != null)
            usuario.setSurname(userProfileReq.getSurname());
        if (userProfileReq.getUserIdentifier() != null)
            usuario.setUserIdentifier(userProfileReq.getUserIdentifier());
        if (userProfileReq.getUserIdentifier() != null)
            usuario.setLocation(userProfileReq.getLocation());
        if (userProfileReq.getDescription() != null)
            usuario.setDescription(userProfileReq.getDescription());
        if (userProfileReq.getPreferedPosition() != null)
            usuario.setPreferedPosition(userProfileReq.getPreferedPosition());
        if (userProfileReq.getPlayStyle() != null)
            usuario.setPlayStyle(userProfileReq.getPlayStyle());
        if (userProfileReq.getCelular() != null)
            usuario.setCelular(userProfileReq.getCelular());

    }
}
