package com.example.demospring.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

@Entity
@DiscriminatorValue("Professor")
public class Professor extends Funcionario {

    @Column(nullable = true)
    private Double salario;

    @OneToMany(mappedBy = "funcionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Classe> classes = new ArrayList<>();

    // Construtor vazio
    public Professor() {
        super();
    }

    // Construtor com parâmetros
    public Professor(String nome, String cpf, int idade, Double salario) {
        super(nome, cpf, idade);
        this.salario = salario;
    }

    // Getters e Setters
    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public List<Classe> getClasses() {
        return classes;
    }

    public void setClasses(List<Classe> classes) {
        this.classes = classes;
    }

    // Adicionar uma classe ao professor e garantir a consistência do relacionamento bidirecional
    public void adicionarClasse(Classe classe) {
        this.classes.add(classe);
        classe.setFuncionario(this);  // Atualiza a referência do professor na classe
    }

    // Remover uma classe do professor e garantir a consistência do relacionamento bidirecional
    public void removerClasse(Classe classe) {
        this.classes.remove(classe);
        classe.setFuncionario(null);  // Remove a referência do professor na classe
    }
}
