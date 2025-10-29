package com.partidoya.api.repository;

import com.partidoya.api.model.Cancelacion;
import com.partidoya.api.model.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CancelacionRepo  extends JpaRepository<Cancelacion, Integer>,
        JpaSpecificationExecutor<Cancelacion> {

}

