package com.partidoya.api.repository;

import com.partidoya.api.model.Participacion;
import com.partidoya.api.model.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ParticipacionRepo  extends JpaRepository<Participacion, Integer>,
        JpaSpecificationExecutor<Participacion> {

}

