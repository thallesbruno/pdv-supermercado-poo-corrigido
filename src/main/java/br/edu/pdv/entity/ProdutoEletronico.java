package br.edu.pdv.entity;

import jakarta.persistence.Entity;
import java.math.BigDecimal;

@Entity
public class ProdutoEletronico extends Produto {
    private int mesesGarantia;

    protected ProdutoEletronico() {}

    public ProdutoEletronico(String nome, BigDecimal preco, int estoque, Categoria categoria, int mesesGarantia) {
        super(nome, preco, estoque, categoria);
        if (mesesGarantia < 0) throw new IllegalArgumentException("Garantia não pode ser negativa.");
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public BigDecimal calcularDesconto() {
        if (mesesGarantia >= 12) {
            return getPreco().multiply(new BigDecimal("0.05"));
        }
        return BigDecimal.ZERO;
    }

    public int getMesesGarantia() { return mesesGarantia; }
}
