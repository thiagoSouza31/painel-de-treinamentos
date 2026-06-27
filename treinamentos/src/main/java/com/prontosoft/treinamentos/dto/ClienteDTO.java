package com.prontosoft.treinamentos.dto;

import com.prontosoft.treinamentos.entity.Cliente;
import com.prontosoft.treinamentos.validation.ValidCpfCnpj;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteDTO {

    private Long id;
    private String nomeProprietario;
    private String razaoSocial;
    @ValidCpfCnpj
    private String cpfCnpj;
    private String telefone;
    private Cliente.Plano plano;
    private String dominios;

    // Converte entidade → DTO
    public static ClienteDTO fromEntity(Cliente cliente) {
        return ClienteDTO.builder()
                .id(cliente.getId())
                .nomeProprietario(cliente.getNomeProprietario())
                .razaoSocial(cliente.getRazaoSocial())
                .cpfCnpj(cliente.getCpfCnpj())
                .telefone(cliente.getTelefone())
                .plano(cliente.getPlano())
                .dominios(cliente.getDominios())
                .build();
    }
}