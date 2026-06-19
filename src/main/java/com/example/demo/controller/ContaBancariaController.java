package com.example.demo.controller;

import com.example.demo.model.ContaBancaria;
import com.example.demo.service.ContaBancariaService;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contas")
public class ContaBancariaController {

    private final ContaBancariaService service;

    public ContaBancariaController(ContaBancariaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ContaBancaria> criarConta(@RequestBody ContaBancaria conta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criarConta(conta));
    }

    @GetMapping
    public List<ContaBancaria> buscarTodasContas() {
        return service.buscarTodasContas();
    }

    @GetMapping("/{id}")
    public ContaBancaria buscarContaPorId(@PathVariable Long id) {
        return service.buscarContaPorId(id);
    }

    @PutMapping("/{id}/depositar")
    public ContaBancaria depositar(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        return service.depositar(id, obterValor(payload));
    }

    @PutMapping("/{id}/sacar")
    public ContaBancaria sacar(@PathVariable Long id, @RequestBody Map<String, Double> payload) {
        return service.sacar(id, obterValor(payload));
    }

    @PutMapping("/{id}/status")
    public ContaBancaria ativarDesativarConta(@PathVariable Long id, @RequestParam boolean ativa) {
        return service.ativarDesativarConta(id, ativa);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> tratarErro(RuntimeException exception) {
        return ResponseEntity.badRequest().body(Map.of("erro", exception.getMessage()));
    }

    private double obterValor(Map<String, Double> payload) {
        Double valor = payload.get("valor");
        if (valor == null) {
            throw new RuntimeException("Informe o campo valor.");
        }
        return valor;
    }
}
