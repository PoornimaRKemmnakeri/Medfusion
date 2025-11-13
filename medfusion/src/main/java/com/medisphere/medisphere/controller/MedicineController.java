package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.Medicine;
import com.medisphere.medisphere.repository.MedicineRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin
public class MedicineController {
    private final MedicineRepository repo;
    public MedicineController(MedicineRepository repo){this.repo=repo;}
    @GetMapping
    public List<Medicine> all(){return repo.findAll();}
    @PostMapping
    public Medicine create(@RequestBody Medicine m){return repo.save(m);} 
}
