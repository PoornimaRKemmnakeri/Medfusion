package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.Patient;
import com.medisphere.medisphere.repository.PatientRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin
public class PatientController {
    private final PatientRepository repo;
    public PatientController(PatientRepository repo){this.repo=repo;}
    @GetMapping
    public List<Patient> all(){return repo.findAll();}
    @PostMapping
    public Patient create(@RequestBody Patient p){return repo.save(p);} 
}
