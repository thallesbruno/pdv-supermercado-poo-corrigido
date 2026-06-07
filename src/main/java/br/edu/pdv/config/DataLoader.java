package br.edu.pdv.config;

import br.edu.pdv.entity.*;
import br.edu.pdv.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {
    private final CategoriaRepository categoriaRepository;
    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;
    private final FuncionarioRepository funcionarioRepository;

    public DataLoader(CategoriaRepository categoriaRepository,
                      ProdutoRepository produtoRepository,
                      ClienteRepository clienteRepository,
                      FuncionarioRepository funcionarioRepository) {
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    @Override
    public void run(String... args) {
        Categoria alimentos = categoriaRepository.save(new Categoria("Alimentos"));
        Categoria eletronicos = categoriaRepository.save(new Categoria("Eletrônicos"));

        produtoRepository.save(new ProdutoPerecivel(
                "Leite Integral", new BigDecimal("6.50"), 20, alimentos, LocalDate.now().plusDays(2)));
        produtoRepository.save(new ProdutoEletronico(
                "Calculadora", new BigDecimal("80.00"), 10, eletronicos, 12));

        clienteRepository.save(new Cliente("Maria Souza", "11122233344"));
        funcionarioRepository.save(new Funcionario("Carlos Lima", "Caixa"));
    }
}
