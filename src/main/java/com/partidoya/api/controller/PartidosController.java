package com.partidoya.api.controller;

import com.partidoya.api.dto.req.ParticipacionReq;
import com.partidoya.api.dto.req.PartidoReq;
import com.partidoya.api.dto.res.PartidoRes;
import com.partidoya.api.model.Usuario;
import com.partidoya.api.service.PartidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partidos")
@RequiredArgsConstructor
public class PartidosController {
    private final PartidoService partidoService;
    @PostMapping()
    public ResponseEntity<PartidoRes> save(@RequestBody PartidoReq partido) {
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return new ResponseEntity<>(partidoService.create(partido, user), HttpStatus.CREATED);
    }

    @GetMapping("/jugadores/competitivo")
    public ResponseEntity<List<PartidoRes>> findAllJugCompetitivo() {
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(partidoService.getPartidosJug(user.getId(),"COMPETITIVO"));
    }
    @GetMapping("/jugadores/recreativo")
    public ResponseEntity<List<PartidoRes>> findAllJugRecreativo() {
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(partidoService.getPartidosJug(user.getId(),"RECREATIVO"));
    }

    @GetMapping("/equipo/competitivo")
    public ResponseEntity<List<PartidoRes>> findAllEquiCompetitivo() {
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(partidoService.getPartidosEqui(user.getId(),"COMPETITIVO"));
    }
    @GetMapping("/equipo/recreativo")
    public ResponseEntity<List<PartidoRes>> findAllEquiRecreativo() {
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ResponseEntity.ok(partidoService.getPartidosEqui(user.getId(),"RECREATIVO"));
    }


    @PostMapping("/jugadores/{idPartido}")
    public ResponseEntity<Void> joinMatchTeam(@PathVariable Integer idPartido, @RequestBody ParticipacionReq partReq){

        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        partidoService.newPlayer(partReq.getPosicion(),user,idPartido);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/equipo/{idPartido}")
    public ResponseEntity<Void> joinMatchPlayer(@PathVariable Integer idPartido){

        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        partidoService.newTeam(user,idPartido);

        return ResponseEntity.ok().build();
    }

   /* @GetMapping("/usuario/jugadores")
    public ResponseEntity<List<PartidoRes>> findUserPlayerMatches(){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(partidoService.getUserPlayerMatches(user));
    }

    @GetMapping("/usuario/equipo")
    public ResponseEntity<List<PartidoRes>> findUserTeamMatches(){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(partidoService.getUserTeamMatches(user));

    }*/

    @GetMapping("/usuario/jugador")
    public ResponseEntity<List<PartidoRes>> findUserMatchesAsPlayer(){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(partidoService.getUserMatchesAsPlayer(user));

    }
    @GetMapping("/usuario/organizador")
    public ResponseEntity<List<PartidoRes>> findUserMatchesAsOrganizer(){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return ResponseEntity.ok(partidoService.getUserMatchesAsOrganizer(user));

    }

    @PostMapping("/cancelar/{idPartido}")
    public ResponseEntity<Void> leaveMatch(@PathVariable Integer idPartido){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        partidoService.leaveMatch(user, idPartido);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/descartar/{idPartido}")
    public ResponseEntity<Void> discardMatch(@PathVariable Integer idPartido){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        partidoService.discardMatch(user,idPartido);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/suspender/{idPartido}")
    public ResponseEntity<Void> suspendMatch(@PathVariable Integer idPartido){
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        partidoService.suspendMatch(user, idPartido);

        return ResponseEntity.ok().build();
    }
}
