package com.prontosoft.treinamentos.controller;

import com.prontosoft.treinamentos.dto.ClienteDTO;
import com.prontosoft.treinamentos.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteDTO> salvar(@Valid @RequestBody ClienteDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.salvarCliente(dto));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> listar() {
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarClientePorId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<ClienteDTO> buscarPorCpfCnpj(@RequestParam String cpfCnpj) {
        return ResponseEntity.ok(clienteService.buscarClientePorCpfCnpj(cpfCnpj));
    }

    @GetMapping("/buscar/razao")
    public ResponseEntity<List<ClienteDTO>> buscarPorRazaoSocial(@RequestParam String razaoSocial) {
        return ResponseEntity.ok(clienteService.buscarPorRazaoSocial(razaoSocial));
    }

    @GetMapping("/buscar/proprietario")
    public ResponseEntity<List<ClienteDTO>> buscarPorProprietario(@RequestParam String nomeProprietario) {
        return ResponseEntity.ok(clienteService.buscarPorProprietario(nomeProprietario));
    }

    @GetMapping("/buscar/dominio")
    public ResponseEntity<List<ClienteDTO>> buscarPorDominio(@RequestParam String dominio) {
        return ResponseEntity.ok(clienteService.buscarPorDominio(dominio));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ClienteDTO dto) {
        return ResponseEntity.ok(clienteService.atualizarCliente(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clienteService.deletarCliente(id);
        return ResponseEntity.noContent().build();
    }
}