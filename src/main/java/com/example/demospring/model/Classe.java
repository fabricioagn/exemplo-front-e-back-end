package com.example.demospring.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@SuppressWarnings("unused")
@Entity
@DiscriminatorValue("Classe")
public class Classe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String disciplina;

    @ManyToMany(mappedBy = "classes")
    private List<Aluno> alunos = new ArrayList<>();

    // Relacionamento com Professor
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_cpf", nullable = true)  // Chave estrangeira para o Professor
    private Professor funcionario;

    // Construtor vazio
    public Classe() {
        
    }

    // Construtor com parâmetro
    public Classe(String disciplina) {
        this.disciplina = disciplina;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }

    public Professor getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Professor funcionario) {
        this.funcionario = funcionario;
    }

    // Adicionando um aluno à lista e sincronizando no outro lado do relacionamento
    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno);
        aluno.getClasses().add(this);
    }

    // Removendo um aluno da lista e sincronizando no outro lado do relacionamento
    public void removerAluno(Aluno aluno) {
        this.alunos.remove(aluno);
        aluno.getClasses().remove(this);
    }
}
