package com.example.demospring.model;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_funcionarioa", discriminatorType = DiscriminatorType.STRING)
public abstract class Funcionario {

    

    @Column(unique = true, nullable = false)
    private String nome;

    @Id
    @Column(unique = true, nullable = false)
    private String cpf;  // Alterado para String

    @Column(nullable = false)
    private int idade;

    public Funcionario() {
    }

    public Funcionario(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
