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
    @ManyToOne
    @JoinColumn(name = "barrio_id")
    private Barrio location;
    @Enumerated(EnumType.STRING)
    private PlayStyle playStyle;
    @Enumerated(EnumType.STRING)
    private Position preferedPosition;
    private String description;
    @OneToMany(mappedBy = "usuario")
    private List<Participacion> participaciones;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    public String getPlayStyleOption() {
        if (this.playStyle != null)
            return this.playStyle.getDisplayName();
        else
            return "Play style not set";
    }

    public String getPreferedPositionOption() {

        if (this.preferedPosition != null)
            return this.preferedPosition.getDisplayName();
        else
            return "Play style not set";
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
