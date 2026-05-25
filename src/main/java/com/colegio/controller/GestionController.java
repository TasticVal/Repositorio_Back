package com.colegio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.Arrays;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class GestionController {

    @GetMapping("/asignaturas")
    public List<String> getAsignaturas() {
        return Arrays.asList("Software", "BaseDeDatos", "Cloud");
    }
}