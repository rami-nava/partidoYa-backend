package com.partidoya.api.loader;

import java.io.InputStream;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.partidoya.api.model.Barrio;
import com.partidoya.api.repository.BarrioRepo;

@Component
public class BarriosLoader implements CommandLineRunner {

    private final BarrioRepo barrioRepo;
    private final ObjectMapper objectMapper;

    public BarriosLoader(BarrioRepo barrioRepo, ObjectMapper objectMapper) {
        this.barrioRepo = barrioRepo;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if (barrioRepo.count() == 0) {
            InputStream inputStream = new ClassPathResource("/json/barrios.json").getInputStream();
            List<Barrio> barrios = objectMapper.readValue(inputStream,
                    new TypeReference<List<Barrio>>() {
                    });

            barrioRepo.saveAll(barrios);

            System.out.println("Barrios cargados en la BD!");
        }
    }

}
