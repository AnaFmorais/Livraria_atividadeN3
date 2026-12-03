package com.example.livrarian3.service;

import com.example.livrarian3.dto.ClienteRequestDTO;
import com.example.livrarian3.dto.ClienteResponseDTO;
import com.example.livrarian3.entity.Cliente;
import com.example.livrarian3.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public ClienteResponseDTO cadastrar(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setNumeroCarteirinha(dto.getNumeroCarteirinha());

        return converterParaDTO(clienteRepository.save(cliente));
    }

    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public ClienteResponseDTO buscarPorId(Long id) {
        return converterParaDTO(clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado")));
    }

    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setNumeroCarteirinha(dto.getNumeroCarteirinha());

        return converterParaDTO(clienteRepository.save(cliente));
    }

    public void excluir(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        clienteRepository.delete(cliente);
    }

    private ClienteResponseDTO converterParaDTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();

        dto.setId(cliente.getId());
        dto.setNome(cliente.getNome());
        dto.setEmail(cliente.getEmail());
        dto.setNumeroCarteirinha(cliente.getNumeroCarteirinha());

        return dto;
    }
}