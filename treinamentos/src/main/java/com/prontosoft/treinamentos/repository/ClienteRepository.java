package com.prontosoft.treinamentos.repository;

import com.prontosoft.treinamentos.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCpfCnpj(String cpfCnpj);

    Optional<Cliente> findByDominios(String dominios);

    List<Cliente> findByRazaoSocialContainingIgnoreCase(String razaoSocial);

    List<Cliente> findByNomeProprietarioContainingIgnoreCase(String nomeProprietario);

    List<Cliente> findByDominiosContainingIgnoreCase(String dominios);

}