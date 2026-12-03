package com.example.livrarian3.controller;

import com.example.livrarian3.dto.AluguelRequestDTO;
import com.example.livrarian3.dto.AluguelResponseDTO;
import com.example.livrarian3.service.AluguelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alugueis")
public class AluguelController {

    private final AluguelService aluguelService;

    public AluguelController(AluguelService aluguelService) {
        this.aluguelService = aluguelService;
    }

    @PostMapping
    public AluguelResponseDTO cadastrar(@RequestBody AluguelRequestDTO dto) {
        return aluguelService.cadastrar(dto);
    }

    @GetMapping
    public List<AluguelResponseDTO> listarTodos() {
        return aluguelService.listarTodos();
    }

    @GetMapping("/{id}")
    public AluguelResponseDTO buscarPorId(@PathVariable Long id) {
        return aluguelService.buscarPorId(id);
    }

    @PutMapping("/{id}/devolver")
    public AluguelResponseDTO devolver(@PathVariable Long id) {
        return aluguelService.devolver(id);
    }
}