package com.huisa.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name= "clientes")
public class Cliente {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private String nombre;

    private String email;

    private int edad;
}
