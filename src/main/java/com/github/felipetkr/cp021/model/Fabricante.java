package com.github.felipetkr.cp021.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "fabricantes")
public class Fabricante {

    @Id
    private Long id;

    @Column(name = "nome_fabricante", length = 100, nullable = false)
    private String nome;

    @Column(name = "pais_origem", length = 100, nullable = false)
    private String pais;

    @Column(name = "ano_fundacao", nullable = false)
    private Integer anoFundacao;

    @Column(name = "tipo_mercado", length = 100, nullable = false)
    private String segmento;

    @Column(name = "site_oficial", length = 100, nullable = true)
    private String site;
}