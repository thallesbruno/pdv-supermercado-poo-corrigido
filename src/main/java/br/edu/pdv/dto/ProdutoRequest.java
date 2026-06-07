package br.edu.pdv.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProdutoRequest(
        String tipo,
        String nome,
        BigDecimal preco,
        int estoque,
        Long categoriaId,
        LocalDate dataValidade,
        Integer mesesGarantia
) {}
