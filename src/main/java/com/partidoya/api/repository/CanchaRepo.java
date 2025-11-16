package com.partidoya.api.repository;

import com.partidoya.api.model.Cancha;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface CanchaRepo extends JpaRepository<Cancha, Integer> ,
    JpaSpecificationExecutor<Cancha> {

    List<Cancha> findAllByOrderByBarrioAscNombreAsc(); //Primero ordena por barrio de cancha despues por nombre de cancha
                                                        //asi al consultar los barrios de las canchas estan ordenados
}
