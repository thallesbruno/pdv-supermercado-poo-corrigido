package br.edu.pdv.service;

import br.edu.pdv.dto.ItemVendaRequest;
import br.edu.pdv.dto.VendaRequest;
import br.edu.pdv.entity.*;
import br.edu.pdv.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VendaService {
    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final FuncionarioRepository funcionarioRepository;
    private final ProdutoRepository produtoRepository;

    public VendaService(VendaRepository vendaRepository,
                        ClienteRepository clienteRepository,
                        FuncionarioRepository funcionarioRepository,
                        ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.funcionarioRepository = funcionarioRepository;
        this.produtoRepository = produtoRepository;
    }

    @Transactional
    public Venda registrar(VendaRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
        Funcionario caixa = funcionarioRepository.findById(request.caixaId())
                .orElseThrow(() -> new IllegalArgumentException("Caixa não encontrado."));

        Venda venda = new Venda(cliente, caixa);

        for (ItemVendaRequest itemRequest : request.itens()) {
            Produto produto = produtoRepository.findById(itemRequest.produtoId())
                    .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado."));

            produto.baixarEstoque(itemRequest.quantidade());
            venda.adicionarItem(new ItemVenda(produto, itemRequest.quantidade()));
        }

        return vendaRepository.save(venda);
    }

    public List<Venda> listar() {
        return vendaRepository.findAll();
    }
}
