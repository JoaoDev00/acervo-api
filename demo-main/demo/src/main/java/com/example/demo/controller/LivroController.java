package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.LivroModel;
import com.example.demo.repository.LivroRepository;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;

    public LivroController(LivroRepository repository) {
        this.livroRepository = repository;
    }

    @GetMapping
    public List<LivroModel> listarTodos() {
        return livroRepository.findAll();
    }

    @PostMapping
    public LivroModel cadastrar(@RequestBody LivroModel livro) {
        return livroRepository.save(livro);
    }

    @PutMapping("/{id}")
    public LivroModel atualizar(
            @PathVariable Long id,
            @RequestBody LivroModel livroAtualizado) {

        return livroRepository.findById(id)
                .map(livro -> {
                    livro.setTitulo(livroAtualizado.getTitulo());
                    livro.setAutor(livroAtualizado.getAutor());

                    return livroRepository.save(livro);
                })
                .orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        livroRepository.deleteById(id);
    }
}