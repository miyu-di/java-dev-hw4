package com.spacetravel.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "planet")
@Data
@NoArgsConstructor
public class Planet {
    @Id
    @Column(nullable = false, length = 500)
    private String id; // Наприклад: MARS, VEN

    @Column(nullable = false, length = 500)
    private String name;
}