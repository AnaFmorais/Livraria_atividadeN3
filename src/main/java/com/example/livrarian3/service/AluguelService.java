package com.example.livrarian3.service;

import com.example.livrarian3.dto.AluguelRequestDTO;
import com.example.livrarian3.dto.AluguelResponseDTO;
import com.example.livrarian3.entity.Aluguel;
import com.example.livrarian3.entity.Cliente;
import com.example.livrarian3.entity.Livro;
import com.example.livrarian3.repository.AluguelRepository;
import com.example.livrarian3.repository.ClienteRepository;
import com.example.livrarian3.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AluguelService {

    private final AluguelRepository aluguelRepository;
    private final ClienteRepository clienteRepository;
    private final LivroRepository livroRepository;

    public AluguelService(
            AluguelRepository aluguelRepository,
            ClienteRepository clienteRepository,
            LivroRepository livroRepository) {
        this.aluguelRepository = aluguelRepository;
        this.clienteRepository = clienteRepository;
        this.livroRepository = livroRepository;
    }

    public AluguelResponseDTO cadastrar(AluguelRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Livro livro = livroRepository.findById(dto.getLivroId())
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        boolean livroAlugado = aluguelRepository.findAll().stream()
                .anyMatch(a -> a.getLivro().getId().equals(livro.getId())
                        && "ALUGADO".equals(a.getStatus()));

        if (livroAlugado) {
            throw new RuntimeException("Este livro já está alugado");
        }

        Aluguel aluguel = new Aluguel();
        aluguel.setCliente(cliente);
        aluguel.setLivro(livro);
        aluguel.setDataAluguel(LocalDate.now());
        aluguel.setDataDevolucaoPrevista(dto.getDataDevolucaoPrevista());
        aluguel.setStatus("ALUGADO");

        return converterParaDTO(aluguelRepository.save(aluguel));
    }

    public List<AluguelResponseDTO> listarTodos() {
        return aluguelRepository.findAll().stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public AluguelResponseDTO buscarPorId(Long id) {
        Aluguel aluguel = buscarAluguel(id);
        return converterParaDTO(aluguel);
    }

    public AluguelResponseDTO devolver(Long id) {
        Aluguel aluguel = buscarAluguel(id);

        if ("DEVOLVIDO".equals(aluguel.getStatus())) {
            throw new RuntimeException("Este livro já foi devolvido");
        }

        aluguel.setStatus("DEVOLVIDO");
        aluguel.setDataDevolucaoReal(LocalDate.now());

        return converterParaDTO(aluguelRepository.save(aluguel));
    }

    private Aluguel buscarAluguel(Long id) {
        return aluguelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluguel não encontrado"));
    }

    private AluguelResponseDTO converterParaDTO(Aluguel aluguel) {
        AluguelResponseDTO dto = new AluguelResponseDTO();

        dto.setId(aluguel.getId());
        dto.setClienteId(aluguel.getCliente().getId());
        dto.setNomeCliente(aluguel.getCliente().getNome());
        dto.setLivroId(aluguel.getLivro().getId());
        dto.setTituloLivro(aluguel.getLivro().getTitulo());
        dto.setDataAluguel(aluguel.getDataAluguel());
        dto.setDataDevolucaoPrevista(aluguel.getDataDevolucaoPrevista());
        dto.setDataDevolucaoReal(aluguel.getDataDevolucaoReal());
        dto.setStatus(aluguel.getStatus());

        return dto;
    }
}