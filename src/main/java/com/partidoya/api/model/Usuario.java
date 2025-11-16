package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    @Column(nullable = true)
    private String password;
    private String name;
    private String surname;
    private String userIdentifier;
    private String location;
    private String playStyle;
    private String preferedPosition;
    private String description;
    private Integer cancelaciones;
    private String celular;
    @OneToMany(mappedBy = "usuario")
    private List<Participacion> participaciones;
    @OneToMany(mappedBy = "usuario")
    private List<Descarte> descartes;
    @OneToMany(mappedBy = "representante")
    private List<PartidoEquipo> partidosEquipo;
    @OneToMany(mappedBy = "organizador")
    private List<Partido> partidosCreados;

    /*
     * Cambios ciro merge
     * 
     * @ManyToOne
     * 
     * @JoinColumn(name = "barrio_id")
     * private Barrio location;
     * private playstyle playstyle;
     * private position preferedposition;
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    public Integer getCancelaciones() {
        return (this.cancelaciones != null) ? this.cancelaciones : 0;
    }

    public void incrementarCancelaciones() {
        if (this.cancelaciones == null) {
            this.cancelaciones = 0;
        }
        this.cancelaciones++;
    }

    public Integer getPartidosTotalJugados() {
        Integer participacionesJugadas = this.participaciones.stream().filter(p -> p.getPartido().estaJugado()).toList()
                .size();

        Integer partidosEquipoJugados = this.partidosEquipo.stream().filter(p -> p.estaJugado()).toList().size();

        Integer partidosCreadosJugados = this.partidosCreados.stream().filter(p -> p.estaJugado()).toList().size();

        return participacionesJugadas + partidosEquipoJugados + partidosCreadosJugados;
    }

    public Integer getPartidosTotalPorJugar() {
        Integer participacionesPorJugar = this.participaciones.stream()
                .filter(p -> !p.getPartido().estaJugado() && p.getPartido().enHorario()).toList().size();

        Integer partidosEquipoPorJugar = this.partidosEquipo.stream().filter(p -> !p.estaJugado() && p.enHorario())
                .toList().size();

        Integer partidosCreadosPorJugar = this.partidosCreados.stream().filter(p -> !p.estaJugado() && p.enHorario())
                .toList().size();

        return participacionesPorJugar + partidosEquipoPorJugar + partidosCreadosPorJugar;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
    /*
     * Cambios ciro merge
     * public String getPlayStyleOption() {
     * if (this.playStyle != null)
     * return this.playStyle.getDisplayName();
     * else
     * return "Play style not set";
     * }
     * 
     * public String getPreferedPositionOption() {
     * 
     * if (this.preferedPosition != null)
     * return this.preferedPosition.getDisplayName();
     * else
     * return "Play style not set";
     * }
     */

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public Integer calcularReputacion() {
        Integer totalJugados = this.getPartidosTotalJugados();
        Integer totalCancelados = this.getCancelaciones();

        Integer reputacion = 0;

        if (totalJugados + totalCancelados == 0) {
            reputacion = 100; // Jugador nuevo
        } else {
            reputacion = (int) (100.0 * totalJugados / (totalJugados + totalCancelados));
        }

        return reputacion;
    }
}
