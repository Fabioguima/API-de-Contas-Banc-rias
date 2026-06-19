package com.example.demo.config;

import com.example.demo.model.ContaBancaria;
import com.example.demo.repository.ContaBancariaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DadosIniciaisConfig {

    @Bean
    CommandLineRunner inserirDadosIniciais(ContaBancariaRepository repository) {
        return args -> {
            ContaBancaria conta1 = new ContaBancaria("0001", "Ana Silva", true);
            conta1.depositar(500.0);

            ContaBancaria conta2 = new ContaBancaria("0002", "Joao Santos", true);
            conta2.depositar(250.0);

            ContaBancaria conta3 = new ContaBancaria("0003", "Carlos Lima", false);

            repository.save(conta1);
            repository.save(conta2);
            repository.save(conta3);
        };
    }
}
