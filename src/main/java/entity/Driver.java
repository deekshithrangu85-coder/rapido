package com.example.rapido.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "drivers",
        indexes = {
                @Index(columnList = "email"),
                @Index(columnList = "available"),
                @Index(columnList = "online")
        }
)
public class Driver extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    private String vehicleNumber;

    private String vehicleModel;

    private String vehicleType;

    private Boolean available = false;

    private Boolean online = false;

    private Double currentLatitude;

    private Double currentLongitude;
}