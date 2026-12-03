package com.example.livrarian3.service;

import com.example.livrarian3.dto.LivroRequestDTO;
import com.example.livrarian3.dto.LivroResponseDTO;
import com.example.livrarian3.entity.Livro;
import com.example.livrarian3.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public LivroResponseDTO cadastrar(LivroRequestDTO dto) {
        Livro livro = new Livro();

        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setCodigoIsbn(dto.getCodigoIsbn());
        livro.setPreco(dto.getPreco());
        livro.setAnoPublicacao(dto.getAnoPublicacao());

        return converterParaDTO(livroRepository.save(livro));
    }

    public List<LivroResponseDTO> listarTodos() {
        return livroRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public LivroResponseDTO buscarPorId(Long id) {
        Livro livro = buscarLivro(id);
        return converterParaDTO(livro);
    }

    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto) {
        Livro livro = buscarLivro(id);

        livro.setTitulo(dto.getTitulo());
        livro.setAutor(dto.getAutor());
        livro.setCodigoIsbn(dto.getCodigoIsbn());
        livro.setPreco(dto.getPreco());
        livro.setAnoPublicacao(dto.getAnoPublicacao());

        return converterParaDTO(livroRepository.save(livro));
    }

    public void excluir(Long id) {
        Livro livro = buscarLivro(id);
        livroRepository.delete(livro);
    }

    private Livro buscarLivro(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));
    }

    private LivroResponseDTO converterParaDTO(Livro livro) {
        LivroResponseDTO dto = new LivroResponseDTO();

        dto.setId(livro.getId());
        dto.setTitulo(livro.getTitulo());
        dto.setAutor(livro.getAutor());
        dto.setCodigoIsbn(livro.getCodigoIsbn());
        dto.setPreco(livro.getPreco());
        dto.setAnoPublicacao(livro.getAnoPublicacao());

        return dto;
    }
}