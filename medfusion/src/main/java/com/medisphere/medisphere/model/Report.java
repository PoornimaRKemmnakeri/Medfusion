package com.medisphere.medisphere.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name="reports")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Report {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Patient patient;
    private String reportName;
    private String filePath;
    private LocalDateTime uploadDate;
}
