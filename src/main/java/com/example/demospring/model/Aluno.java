package com.example.demospring.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Aluno {

    private String nome;
    
    private String email;
    
    private String ra;
    
    @Id
    private String cpf;  // Alterado para String
    
    private int idade;

    @ManyToMany(cascade = CascadeType.PERSIST) // Usando apenas CascadeType.PERSIST
    @JoinTable(
        name = "aluno_classe", 
        joinColumns = @JoinColumn(name = "aluno_cpf"), 
        inverseJoinColumns = @JoinColumn(name = "classe_id")
    )
    private List<Classe> classes = new ArrayList<>();

    // Construtor vazio necessário para o JPA
    public Aluno() {}

    // Construtor com parâmetros
    public Aluno(String nome, String email, String ra, String cpf, int idade) {
        this.nome = nome;
        this.email = email;
        this.ra = ra;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Construtor com classes associadas
    public Aluno(String nome, String email, String ra, String cpf, int idade, List<Classe> classes) {
        this(nome, email, ra, cpf, idade);  // Chama o construtor principal
        this.classes = classes;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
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

    public List<Classe> getClasses() {
        return classes;
    }

    public void setClasses(List<Classe> classes) {
        this.classes = classes;
    }

    // Métodos para manter a consistência do relacionamento
    public void adicionarClasse(Classe classe) {
        this.classes.add(classe);
        classe.getAlunos().add(this);  // Sincroniza o outro lado
    }

    public void removerClasse(Classe classe) {
        this.classes.remove(classe);
        classe.getAlunos().remove(this);  // Sincroniza o outro lado
    }
}
