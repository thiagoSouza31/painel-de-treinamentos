package com.prontosoft.treinamentos.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "cliente")
@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cliente")
    @SequenceGenerator(name = "seq_cliente", sequenceName = "SEQ_CLIENTE", allocationSize = 1)
    private Long id;

    @Column(name = "nome_proprietario", nullable = false, length = 100)
    private String nomeProprietario;

    @Column(name = "razao_social", nullable = false, length = 150)
    private String razaoSocial;

    @Column(name = "cpf_cnpj", nullable = false, length = 18)
    private String cpfCnpj;

    @Column(name = "telefone", nullable = false, length = 20)
    private String telefone;

    @Enumerated(EnumType.STRING)
    @Column(name = "plano", nullable = false, length = 20)
    private Plano plano;

    @Column(name = "dominios", unique = true, length = 300)
    private String dominios;

    public enum Plano {
        PRONTO_NOTA,
        PRONTO_EVO,
        PRONTO_PLUS,
        PRONTO_ULTRA
    }
}