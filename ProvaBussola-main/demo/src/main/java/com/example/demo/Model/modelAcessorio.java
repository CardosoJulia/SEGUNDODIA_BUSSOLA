package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class modelAcessorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
}