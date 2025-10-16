package com.partidoya.api.loader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partidoya.api.model.Cancha;
import com.partidoya.api.repository.CanchaRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component

public class CanchasLoader implements CommandLineRunner {

    private final CanchaRepo canchaRepo;
    private final ObjectMapper objectMapper;

    public CanchasLoader(CanchaRepo canchaRepo, ObjectMapper objectMapper) {
        this.canchaRepo = canchaRepo;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if(canchaRepo.count() == 0) { //Si esta vacia la BD la cargo
            InputStream inputStream = new ClassPathResource("/json/canchas.json").getInputStream();
            List<Cancha> canchas = objectMapper.readValue(inputStream, new TypeReference<List<Cancha>>() {
            });


            canchaRepo.saveAll(canchas);

            System.out.println("Canchas cargadas en la BD!");
        }
    }


}
