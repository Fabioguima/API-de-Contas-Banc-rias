package com.example.demo.service;

import com.example.demo.model.ContaBancaria;
import com.example.demo.repository.ContaBancariaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ContaBancariaService {

    private final ContaBancariaRepository repository;

    public ContaBancariaService(ContaBancariaRepository repository) {
        this.repository = repository;
    }

    public ContaBancaria criarConta(ContaBancaria conta) {
        if (conta.getSaldo() == null) {
            conta.setSaldo(0.0);
        }
        return repository.save(conta);
    }

    public List<ContaBancaria> buscarTodasContas() {
        return repository.findAll();
    }

    public ContaBancaria buscarContaPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta nao encontrada."));
    }

    public ContaBancaria depositar(Long id, double valor) {
        ContaBancaria conta = buscarContaPorId(id);
        conta.depositar(valor);
        return repository.save(conta);
    }

    public ContaBancaria sacar(Long id, double valor) {
        ContaBancaria conta = buscarContaPorId(id);
        conta.sacar(valor);
        return repository.save(conta);
    }

    public ContaBancaria ativarDesativarConta(Long id, boolean ativa) {
        ContaBancaria conta = buscarContaPorId(id);
        conta.setAtiva(ativa);
        return repository.save(conta);
    }
}
