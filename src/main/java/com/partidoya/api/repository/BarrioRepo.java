
package com.partidoya.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.partidoya.api.model.Barrio;

import java.util.List;

public interface BarrioRepo extends JpaRepository<Barrio, Long>,
                                JpaSpecificationExecutor<Barrio> {

    List<Barrio> findAllByOrderByNombreAsc();
}
