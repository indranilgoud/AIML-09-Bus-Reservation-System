package com.busreservation.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "buses")
@Data
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String busNumber;

    private String busType; // AC, Non-AC, Sleeper

    private Integer totalSeats;

    private String operatorName;
}
