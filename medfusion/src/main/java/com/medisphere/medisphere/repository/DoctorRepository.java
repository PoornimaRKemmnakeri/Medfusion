package com.medisphere.medisphere.repository;

import com.medisphere.medisphere.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> { }
