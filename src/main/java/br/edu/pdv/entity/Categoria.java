package br.edu.pdv.entity;

import jakarta.persistence.*;

@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    protected Categoria() {
        // Construtor protegido exigido pelo JPA.
    }

    public Categoria(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome da categoria é obrigatório.");
        }
        this.nome = nome;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }

    public void renomear(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new IllegalArgumentException("Nome da categoria é obrigatório.");
        }
        this.nome = novoNome;
    }
}
