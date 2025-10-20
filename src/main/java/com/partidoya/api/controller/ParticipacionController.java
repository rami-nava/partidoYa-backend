package com.partidoya.api.controller;

import com.partidoya.api.dto.res.ParticipacionRes;
import com.partidoya.api.model.Usuario;
import com.partidoya.api.service.ParticipacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/participaciones")
@RequiredArgsConstructor
public class ParticipacionController {
    private final ParticipacionService participacionService;

    @GetMapping("/usuario")
    public ResponseEntity<List<ParticipacionRes>> findUserParticipations(){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(participacionService.getUserParticipations(user));
    }
}
