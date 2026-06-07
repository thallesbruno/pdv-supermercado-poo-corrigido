package br.edu.pdv.entity;

import jakarta.persistence.Entity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
public class ProdutoPerecivel extends Produto {
    private LocalDate dataValidade;

    protected ProdutoPerecivel() {}

    public ProdutoPerecivel(String nome, BigDecimal preco, int estoque, Categoria categoria, LocalDate dataValidade) {
        super(nome, preco, estoque, categoria);
        if (dataValidade == null) throw new IllegalArgumentException("Data de validade é obrigatória.");
        this.dataValidade = dataValidade;
    }

    @Override
    public BigDecimal calcularDesconto() {
        long dias = ChronoUnit.DAYS.between(LocalDate.now(), dataValidade);
        if (dias <= 3) {
            return getPreco().multiply(new BigDecimal("0.20"));
        }
        return BigDecimal.ZERO;
    }

    public boolean estaVencido() {
        return dataValidade.isBefore(LocalDate.now());
    }

    public LocalDate getDataValidade() { return dataValidade; }
}
