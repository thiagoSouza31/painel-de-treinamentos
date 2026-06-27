package com.prontosoft.treinamentos.service;

import com.prontosoft.treinamentos.dto.ClienteDTO;
import com.prontosoft.treinamentos.entity.Cliente;
import com.prontosoft.treinamentos.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public ClienteDTO salvarCliente(ClienteDTO dto) {
        if (dto.getDominios() != null && !dto.getDominios().isBlank()) {
            repository.findByDominios(dto.getDominios()).ifPresent(c -> {
                throw new RuntimeException("Este domínio já está cadastrado para outro cliente.");
            });
        }

        Cliente cliente = Cliente.builder()
                .nomeProprietario(dto.getNomeProprietario())
                .razaoSocial(dto.getRazaoSocial())
                .cpfCnpj(dto.getCpfCnpj())
                .telefone(dto.getTelefone())
                .plano(dto.getPlano())
                .dominios(dto.getDominios())
                .build();

        return ClienteDTO.fromEntity(repository.saveAndFlush(cliente));
    }

    public List<ClienteDTO> listarClientes() {
        return repository.findAll()
                .stream()
                .map(ClienteDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ClienteDTO buscarClientePorId(Long id) {
        return repository.findById(id)
                .map(ClienteDTO::fromEntity)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));
    }

    public ClienteDTO buscarClientePorCpfCnpj(String cpfCnpj) {
        return repository.findByCpfCnpj(cpfCnpj)
                .map(ClienteDTO::fromEntity)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));
    }

    public List<ClienteDTO> buscarPorRazaoSocial(String razaoSocial) {
        return repository.findByRazaoSocialContainingIgnoreCase(razaoSocial)
                .stream()
                .map(ClienteDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ClienteDTO atualizarCliente(Long id, ClienteDTO dto) {
        Cliente clienteEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado!"));

        String novoDominio = dto.getDominios() != null ? dto.getDominios() : clienteEntity.getDominios();
        if (novoDominio != null && !novoDominio.isBlank()) {
            repository.findByDominios(novoDominio).ifPresent(c -> {
                if (!c.getId().equals(id)) {
                    throw new RuntimeException("Este domínio já está cadastrado para outro cliente.");
                }
            });
        }

        Cliente clienteAtualizado = Cliente.builder()
                .id(clienteEntity.getId())
                .nomeProprietario(dto.getNomeProprietario() != null ? dto.getNomeProprietario() : clienteEntity.getNomeProprietario())
                .razaoSocial(dto.getRazaoSocial() != null ? dto.getRazaoSocial() : clienteEntity.getRazaoSocial())
                .cpfCnpj(dto.getCpfCnpj() != null ? dto.getCpfCnpj() : clienteEntity.getCpfCnpj())
                .telefone(dto.getTelefone() != null ? dto.getTelefone() : clienteEntity.getTelefone())
                .plano(dto.getPlano() != null ? dto.getPlano() : clienteEntity.getPlano())
                .dominios(dto.getDominios() != null ? dto.getDominios() : clienteEntity.getDominios())
                .build();

        return ClienteDTO.fromEntity(repository.saveAndFlush(clienteAtualizado));
    }

    public List<ClienteDTO> buscarPorProprietario(String nomeProprietario) {
        return repository.findByNomeProprietarioContainingIgnoreCase(nomeProprietario)
                .stream()
                .map(ClienteDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<ClienteDTO> buscarPorDominio(String dominio) {
        return repository.findByDominiosContainingIgnoreCase(dominio)
                .stream()
                .map(ClienteDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public void deletarCliente(Long id) {
        repository.deleteById(id);
    }
}