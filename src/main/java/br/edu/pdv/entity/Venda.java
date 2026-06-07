package br.edu.pdv.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
public class Venda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    @ManyToOne(optional = false)
    private Cliente cliente;

    @ManyToOne(optional = false)
    private Funcionario caixa;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "venda_id")
    private List<ItemVenda> itens = new ArrayList<>();

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    protected Venda() {}

    public Venda(Cliente cliente, Funcionario caixa) {
        if (cliente == null) throw new IllegalArgumentException("Cliente é obrigatório.");
        if (caixa == null) throw new IllegalArgumentException("Caixa é obrigatório.");
        this.cliente = cliente;
        this.caixa = caixa;
        this.dataHora = LocalDateTime.now();
    }

    public void adicionarItem(ItemVenda item) {
        if (item == null) throw new IllegalArgumentException("Item é obrigatório.");
        itens.add(item);
        recalcularTotal();
    }

    private void recalcularTotal() {
        this.total = itens.stream()
                .map(ItemVenda::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public Long getId() { return id; }
    public LocalDateTime getDataHora() { return dataHora; }
    public Cliente getCliente() { return cliente; }
    public Funcionario getCaixa() { return caixa; }
    public List<ItemVenda> getItens() { return Collections.unmodifiableList(itens); }
    public BigDecimal getTotal() { return total; }
}
