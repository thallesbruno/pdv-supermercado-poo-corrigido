package br.edu.pdv.controller;

import br.edu.pdv.dto.ProdutoRequest;
import br.edu.pdv.entity.Produto;
import br.edu.pdv.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto cadastrar(@RequestBody ProdutoRequest request) {
        return produtoService.cadastrar(request);
    }

    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }
}
