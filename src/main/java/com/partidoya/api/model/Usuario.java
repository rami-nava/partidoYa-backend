package com.partidoya.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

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
    private String password;
    private String name;
    private String surname;
    private String userIdentifier;
    private String location;
    private String playStyle;
    private String preferedPosition;
    private String description;
    private Integer cancelaciones;
    @OneToMany(mappedBy = "usuario")
    private List<Participacion> participaciones;
    @OneToMany(mappedBy = "usuario")
    private List<Descarte> descartes;
    @OneToMany(mappedBy = "representante")
    private List<PartidoEquipo> partidosEquipo;
    @OneToMany(mappedBy = "organizador")
    private List<Partido> partidosCreados;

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
        return this.participaciones.size() + this.partidosEquipo.size() + this.partidosCreados.size();
    }

    @Override
    public String getUsername() {
        return this.email;
    }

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
}
