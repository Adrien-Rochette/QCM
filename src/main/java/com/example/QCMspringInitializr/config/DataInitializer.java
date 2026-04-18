package com.example.QCMspringInitializr.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.QCMspringInitializr.model.Category;
import com.example.QCMspringInitializr.repository.CategoryRepository;

@Configuration // 🚩 Très important : dit à Spring de lire ce fichier au démarrage
public class DataInitializer {

    @Bean // 🚩 Dit à Spring d'exécuter cette fonction
    CommandLineRunner initDatabase(CategoryRepository repository) {
        return args -> {
            // On vérifie si la base est déjà pleine pour ne pas créer de doublons
            if (repository.count() == 0) {
                System.out.println("🛠️ Injection des données de test...");
                repository.save(new Category("Java Programming"));
                repository.save(new Category("Cybersécurité Orange"));
                repository.save(new Category("DevOps & Docker"));
                System.out.println("✅ Données injectées !");
            }
        };
    }
}