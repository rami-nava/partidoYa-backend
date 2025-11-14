package com.partidoya.api.service;

import com.partidoya.api.dto.res.UserProfileRes;
import com.partidoya.api.model.Barrio;
import com.partidoya.api.model.Usuario;
import com.partidoya.api.repository.BarrioRepo;
import com.partidoya.api.repository.UserRepo;
import com.partidoya.api.security.dto.RegisterReq;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.partidoya.api.mapper.UserMapper;
import com.partidoya.api.dto.req.UserProfileReq;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    // private final BarrioRepo barrioRepo;

    public Usuario findUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User with email " + email + " not found"));
    }

    public boolean userExists(String email) {
        return userRepo.findByEmail(email).isPresent();
    }

    public UserProfileRes updateUserProfile(Long id, UserProfileReq profile) {
        Usuario user = userRepo.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("Couldnt get user profile"));
        /*
         * Cambios ciro merge
         * if (profile.getLocation() != null) {
         * Barrio barrio = barrioRepo.findById(profile.getLocation())
         * .orElseThrow(() -> new IllegalArgumentException("Barrio not found"));
         * user.setLocation(barrio);
         * }
         */
        userMapper.update(profile, user);
        userRepo.save(user);

        UserProfileRes res = userMapper.toUserProfileRes(user);

        return res;

    }

    @Transactional
    public UserProfileRes getProfile(Long id) {
        Usuario user = userRepo.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("Couldnt get user profile"));

        UserProfileRes res = userMapper.toUserProfileRes(user);
        res.setReputation(user.calcularReputacion());
        res.setToPlayMatches(user.getPartidosTotalPorJugar());
        res.setPlayedMatches(user.getPartidosTotalJugados());
        res.setCanceledMatches(user.getCancelaciones());

        return res;
    }

    @Transactional
    public Usuario crearUsuarioCliente(RegisterReq req) {
        String encodedPassword = null;

        if (req.password() != null && !req.password().isBlank()) {
            encodedPassword = passwordEncoder.encode(req.password());
        }
        Usuario usuario = Usuario.builder()
                .email(req.email())
                .password(encodedPassword)
                .build();
        return userRepo.save(usuario);
    }

}
