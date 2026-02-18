package com.empresa.cadastro.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "EMPRESA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    private String nomeFantasia;
    private String inscricaoEstadual;
    private String inscricaoMunicipal;

    private String cnpj;
    private String cpf;

    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cep;

    private String municipio;
    private String uf;
    private String codigoUf;

    private String pais;
    private String codigoPais;
    private String codigoMunicipio;

    private String email;
    private String telefone;

    private String regimeTributario;

    private Boolean discriminaImpostos;
    private Boolean enviarEmailDestinatario;
    private Boolean enviarEmailHomologacao;

    private Boolean habilitaNfe;
    private Boolean habilitaNfce;
    private Boolean habilitaNfse;

    private OffsetDateTime certificadoValidoDe;
    private OffsetDateTime certificadoValidoAte;
    private String certificadoCnpj;

    private OffsetDateTime dataUltimaEmissao;

    private String orientacaoDanfe;
    private Boolean reciboDanfe;

    private String tokenProducao;
    private String tokenHomologacao;
}

