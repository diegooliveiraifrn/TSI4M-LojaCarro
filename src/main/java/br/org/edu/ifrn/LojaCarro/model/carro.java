package br.org.edu.ifrn.LojaCarro.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "carros")
@Data
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String modelo;
    private Integer anoFabricacao;
    private Integer anoModelo;
    private String cor;
    private Integer quilometragem;
    private String tipoCombustivel;
    private String tipoTransmissao;
    private Double preco;

    @Column(length = 1000)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private SituacaoVeiculo situacao = SituacaoVeiculo.DISPONIVEL;

    private String caminhoImagem;
}