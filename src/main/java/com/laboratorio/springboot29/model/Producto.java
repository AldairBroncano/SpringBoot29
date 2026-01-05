package com.laboratorio.springboot29.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "productos")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;
    @Column(nullable = false, length = 120)
    private String nombre;
@Column(nullable = false)
    private double precio;


}
