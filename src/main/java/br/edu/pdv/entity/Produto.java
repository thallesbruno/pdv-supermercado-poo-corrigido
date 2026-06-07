package br.edu.pdv.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(nullable = false)
    private int estoque;

    @ManyToOne(optional = false)
    private Categoria categoria;

    protected Produto() {
        // Necessário para o JPA reconstruir objetos vindos do banco.
    }

    protected Produto(String nome, BigDecimal preco, int estoque, Categoria categoria) {
        validarNome(nome);
        validarPreco(preco);
        if (estoque < 0) throw new IllegalArgumentException("Estoque não pode ser negativo.");
        if (categoria == null) throw new IllegalArgumentException("Categoria é obrigatória.");
        this.nome = nome;
        this.preco = preco.setScale(2, RoundingMode.HALF_UP);
        this.estoque = estoque;
        this.categoria = categoria;
    }

    public abstract BigDecimal calcularDesconto();

    public BigDecimal calcularPrecoFinal() {
        BigDecimal precoFinal = preco.subtract(calcularDesconto());
        return precoFinal.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    public void baixarEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        if (estoque < quantidade) throw new IllegalArgumentException("Estoque insuficiente para o produto: " + nome);
        estoque -= quantidade;
    }

    public void reporEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        estoque += quantidade;
    }

    public void alterarPreco(BigDecimal novoPreco) {
        validarPreco(novoPreco);
        this.preco = novoPreco.setScale(2, RoundingMode.HALF_UP);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do produto é obrigatório.");
    }

    private void validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero.");
        }
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public int getEstoque() { return estoque; }
    public Categoria getCategoria() { return categoria; }
    public String getTipo() { return getClass().getSimpleName(); }
}
