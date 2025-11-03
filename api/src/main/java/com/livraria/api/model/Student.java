package com.livraria.api.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Entidade que representa um Aluno (Student) no sistema.
 */
@Entity
public class Student {

    // Chave primária auto-incrementada
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nome completo do aluno
    private String nome;

    // Número de matrícula (int)
    private Integer matricula;

    // Construtor padrão (necessário para JPA)
    public Student() {
    }

    // Construtor com campos
    public Student(String nome, Integer matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    // --- Getters e Setters ---

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }
}
