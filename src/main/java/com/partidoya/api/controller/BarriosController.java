package com.partidoya.api.controller;

import com.partidoya.api.dto.req.CanchaReq;
import com.partidoya.api.dto.res.CanchaRes;
import com.partidoya.api.repository.specification.CanchaFiltro;
import com.partidoya.api.service.BarriosService;
import com.partidoya.api.service.CanchaService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barrios_aux")
@RequiredArgsConstructor
public class BarriosController {

    private final BarriosService barriosService;

    @GetMapping
    public ResponseEntity<List<String>> getBarrios() {
        return ResponseEntity.ok(barriosService.getBarrios());
    }
}
