package com.partidoya.api.controller;

import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoEquiRes;
import com.partidoya.api.dto.res.PartidoJugRes;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.service.PartidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/partidos")
@RequiredArgsConstructor
public class PartidosController {
    private final PartidoService partidoService;
    @PostMapping()
    public ResponseEntity<PartidoRes> save(@RequestBody PartidoReq partido) {
        System.out.println("NUEVO PARTIDO");
        return new ResponseEntity<>(partidoService.create(partido), HttpStatus.CREATED);
    }

    @GetMapping("/jugadores")
    public ResponseEntity<List<PartidoJugRes>> findAllJug() {
        System.out.println("NUEVA CONSULTA");
        return ResponseEntity.ok(partidoService.getPartidosJug());
    }

    @GetMapping("/equipo")
    public ResponseEntity<List<PartidoEquiRes>> findAllEqui() {
        return ResponseEntity.ok(partidoService.getPartidosEqui());
    }
}
