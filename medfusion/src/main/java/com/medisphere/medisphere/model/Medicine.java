package com.medisphere.medisphere.model;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines")
public class Medicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String dosage;
    private Double price;
    private Integer stock;

    // getters/setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public String getDosage(){return dosage;} public void setDosage(String d){this.dosage=d;}
    public Double getPrice(){return price;} public void setPrice(Double p){this.price=p;}
    public Integer getStock(){return stock;} public void setStock(Integer s){this.stock=s;}
}
