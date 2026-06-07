package br.edu.pdv.controller;

import br.edu.pdv.dto.ClienteRequest;
import br.edu.pdv.entity.Cliente;
import br.edu.pdv.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente cadastrar(@RequestBody ClienteRequest request) {
        return clienteService.cadastrar(request);
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }
}
