package br.edu.pdv.dto;

import java.util.List;

public record VendaRequest(Long clienteId, Long caixaId, List<ItemVendaRequest> itens) {}
