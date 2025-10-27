package com.example.jaxrs;

import com.example.jaxrs.entities.Compte;
import com.example.jaxrs.entities.TypeCompte;
import com.example.jaxrs.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class MsBanqueApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            // Méthode avec setters
            Compte compte1 = new Compte();
            compte1.setSolde(Math.random() * 9000);
            compte1.setDateCreation(LocalDate.now());
            compte1.setType(TypeCompte.EPARGNE);

            Compte compte2 = new Compte();
            compte2.setSolde(Math.random() * 9000);
            compte2.setDateCreation(LocalDate.now());
            compte2.setType(TypeCompte.COURANT);

            Compte compte3 = new Compte();
            compte3.setSolde(Math.random() * 9000);
            compte3.setDateCreation(LocalDate.now());
            compte3.setType(TypeCompte.EPARGNE);

            compteRepository.save(compte1);
            compteRepository.save(compte2);
            compteRepository.save(compte3);

            System.out.println("=== COMPTES CRÉÉS ===");
            compteRepository.findAll().forEach(System.out::println);
        };
    }
}