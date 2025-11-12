package com.partidoya.api.service;

import com.partidoya.api.dto.res.CanchaRes;
import com.partidoya.api.model.Cancha;
import com.partidoya.api.repository.CanchaRepo;
import com.partidoya.api.repository.PartidoRepo;
import com.partidoya.api.repository.specification.CanchaFiltro;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BarriosService {
    private final CanchaRepo canchaRepo;


    public List<String> getBarrios() {
        return canchaRepo.findAll().stream().map(cancha -> cancha.getBarrio()).distinct().collect(Collectors.toList());
    }

}
