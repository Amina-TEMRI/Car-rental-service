package com.coderdot.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "cars")
public class CarEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String color;

    private String transmission;

    private String brand;

    private String type;

    private String modelYear;

    private String description;

    private Integer price;

    @Column(columnDefinition = "longblob")
    private byte[] image;
}
