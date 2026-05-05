package com.github.felipetkr.cp021.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "motos")
public class Moto {

    @Id
    private Long id;

    @Column(name = "nome_moto", length = 100, nullable = false)
    private String nome;

    @Column(name = "nome_marca", length = 100, nullable = false)
    private String marca;

    @Column(name = "cilindradas", nullable = false)
    private Integer cilindradas;

    @Column(name = "ano_fabricacao", nullable = false)
    private Integer ano;

    @Column(name = "cor", length = 50, nullable = true)
    private String cor;
}