package com.example.patientserver.controller;

import com.example.patientserver.entity.Patient;
import com.example.patientserver.repositories.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    private final PatientRepository repository;

    public PatientController(PatientRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient create(@RequestBody Patient patient) {
        patient.setId(null); // id do database tự sinh
        return repository.save(patient);
    }
}
