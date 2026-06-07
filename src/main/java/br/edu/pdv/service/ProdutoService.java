package br.edu.pdv.service;

import br.edu.pdv.dto.ProdutoRequest;
import br.edu.pdv.entity.*;
import br.edu.pdv.repository.CategoriaRepository;
import br.edu.pdv.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Produto cadastrar(ProdutoRequest request) {
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada."));

        Produto produto = switch (request.tipo().toUpperCase()) {
            case "PERECIVEL" -> new ProdutoPerecivel(
                    request.nome(), request.preco(), request.estoque(), categoria, request.dataValidade());
            case "ELETRONICO" -> new ProdutoEletronico(
                    request.nome(), request.preco(), request.estoque(), categoria,
                    request.mesesGarantia() == null ? 0 : request.mesesGarantia());
            default -> throw new IllegalArgumentException("Tipo de produto inválido. Use PERECIVEL ou ELETRONICO.");
        };

        return produtoRepository.save(produto);
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }
}
