package com.medisphere.medisphere.repository;
import com.medisphere.medisphere.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MedicineRepository extends JpaRepository<Medicine,Long>{}
