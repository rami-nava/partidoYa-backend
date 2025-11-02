package com.partidoya.api.service;

import com.partidoya.api.dto.res.UserProfileRes;
import com.partidoya.api.model.Usuario;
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
        res.setReputation(this.calcularReputacion(user));
        res.setToPlayMatches(user.getPartidosTotalPorJugar());
        res.setPlayedMatches(user.getPartidosTotalJugados());
        res.setCanceledMatches(user.getCancelaciones());

        return res;
    }

    @Transactional
    public Usuario crearUsuarioCliente(RegisterReq req) {
        Usuario usuario = Usuario.builder()
                .email(req.email())
                .password(passwordEncoder.encode(req.password()))
                .build();
        return userRepo.save(usuario);
    }

    public Integer calcularReputacion(Usuario usuario) {
        Integer totalJugados = usuario.getPartidosTotalJugados();
        Integer totalCancelados = usuario.getCancelaciones();

        Integer reputacion = 0;

        if (totalJugados + totalCancelados == 0) {
            reputacion = 100; // Jugador nuevo
        } else {
            reputacion = (int) (100.0 * totalJugados / (totalJugados + totalCancelados));
        }

        return reputacion;
    }
}
