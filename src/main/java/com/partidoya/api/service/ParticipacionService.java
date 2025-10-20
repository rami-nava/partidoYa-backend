package com.partidoya.api.service;

import com.partidoya.api.dto.res.ParticipacionRes;
import com.partidoya.api.model.Participacion;
import com.partidoya.api.model.Usuario;
import com.partidoya.api.repository.ParticipacionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParticipacionService {
    private final ParticipacionRepo participacionRepo;

    public List<ParticipacionRes> getUserParticipations(Usuario user){
        List<Participacion> participaciones = participacionRepo.findAll().stream()
                                            .filter(p -> p.getUsuario().getId().equals(user.getId()))
                                            .collect(Collectors.toList());



        return participaciones.stream().map(p -> new ParticipacionRes(p.getPartido().getId(), p.getPosicion())).collect(Collectors.toList());
    }
}
