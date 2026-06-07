package br.edu.pdv.service;

import br.edu.pdv.dto.ClienteRequest;
import br.edu.pdv.entity.Cliente;
import br.edu.pdv.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(ClienteRequest request) {
        return clienteRepository.save(new Cliente(request.nome(), request.cpf()));
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }
}
