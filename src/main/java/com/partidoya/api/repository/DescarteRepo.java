package com.partidoya.api.repository;

import com.partidoya.api.model.Descarte;
import com.partidoya.api.model.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DescarteRepo  extends JpaRepository<Descarte, Integer>,
        JpaSpecificationExecutor<Descarte> {

}

