package com.partidoya.api.controller;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.partidoya.api.dto.res.BarrioRes;
import com.partidoya.api.service.BarrioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/barrios")
@RequiredArgsConstructor
public class BarrioController {
    private final BarrioService barrioService;

    @GetMapping
    public ResponseEntity<List<BarrioRes>> findAll() {
        return ResponseEntity.ok(barrioService.getBarrios());
    }

}
