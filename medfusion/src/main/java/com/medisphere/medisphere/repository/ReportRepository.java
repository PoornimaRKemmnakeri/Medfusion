package com.medisphere.medisphere.repository;

import com.medisphere.medisphere.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Long> {
}
