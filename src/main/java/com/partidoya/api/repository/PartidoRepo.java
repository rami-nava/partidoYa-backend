package com.partidoya.api.repository;

import com.partidoya.api.model.Cancha;
import com.partidoya.api.model.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PartidoRepo extends JpaRepository<Partido, Integer>,
        JpaSpecificationExecutor<Partido> {

}
