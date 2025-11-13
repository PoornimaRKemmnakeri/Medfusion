package com.medisphere.medisphere.repository;

import com.medisphere.medisphere.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> { }
