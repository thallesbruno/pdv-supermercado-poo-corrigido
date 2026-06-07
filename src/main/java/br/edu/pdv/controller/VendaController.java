package br.edu.pdv.controller;

import br.edu.pdv.dto.VendaRequest;
import br.edu.pdv.entity.Venda;
import br.edu.pdv.service.VendaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {
    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Venda registrar(@RequestBody VendaRequest request) {
        return vendaService.registrar(request);
    }

    @GetMapping
    public List<Venda> listar() {
        return vendaService.listar();
    }
}
