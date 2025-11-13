package com.medisphere.medisphere.controller;

import com.medisphere.medisphere.model.Doctor;
import com.medisphere.medisphere.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin
public class DoctorController {
    private final DoctorRepository repo;
    public DoctorController(DoctorRepository r){this.repo=r;}
    @GetMapping public List<Doctor> all(){return repo.findAll();}
    @GetMapping("/{id}") public Doctor one(@PathVariable Long id){return repo.findById(id).orElse(null);}
    @PostMapping public Doctor create(@RequestBody Doctor d){return repo.save(d);}
    @PutMapping("/{id}") public Doctor update(@PathVariable Long id,@RequestBody Doctor d){
        d.setId(id); return repo.save(d);
    }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
