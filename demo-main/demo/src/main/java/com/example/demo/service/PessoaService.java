package com.example.demo.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.UsuarioModel;
import com.example.demo.repository.PessoaRepository;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;
    private final PasswordEncoder passwordEncoder;

    public PessoaService(
            PessoaRepository pessoaRepository,
            PasswordEncoder passwordEncoder) {

        this.pessoaRepository = pessoaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioModel criarPessoa(UsuarioModel pessoa) {

        pessoa.setSenha(passwordEncoder.encode(pessoa.getSenha()));

        return pessoaRepository.save(pessoa);
    }

    public UsuarioModel consultarPessoa(Long id) {

        return pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
    }

    public List<UsuarioModel> listarPessoas() {

        return pessoaRepository.findAll();
    }

    public UsuarioModel atualizarPessoa(Long id, UsuarioModel novosDados) {

        UsuarioModel pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));

        pessoa.setNome(novosDados.getNome());
        pessoa.setEmail(novosDados.getEmail());
        pessoa.setTelefone(novosDados.getTelefone());
        pessoa.setTipoPessoa(novosDados.getTipoPessoa());

        if (novosDados.getSenha() != null && !novosDados.getSenha().isBlank()) {
            pessoa.setSenha(passwordEncoder.encode(novosDados.getSenha()));
        }

        return pessoaRepository.save(pessoa);
    }

    public void excluirPessoa(Long id) {

        if (!pessoaRepository.existsById(id)) {
            throw new RuntimeException("Pessoa não encontrada");
        }

        pessoaRepository.deleteById(id);
    }
}