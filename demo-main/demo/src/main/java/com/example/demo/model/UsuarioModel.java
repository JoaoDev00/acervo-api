package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.*;

@Table(name = "pessoa")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class UsuarioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório.")
    @Size(
        min = 3,
        max = 50,
        message = "O nome deve ter entre 3 e 50 caracteres."
    )
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Insira um formato de e-mail válido.")
    private String email;

    @JsonIgnore
    private String senha;

    private String telefone;

    @Enumerated(EnumType.STRING)
    private TipoPessoa tipoPessoa;

    public UsuarioModel(
            String nome,
            String email,
            String senha,
            String telefone,
            TipoPessoa tipoPessoa) {

        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
        this.tipoPessoa = tipoPessoa;
    }
}