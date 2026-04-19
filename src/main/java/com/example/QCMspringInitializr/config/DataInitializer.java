package com.example.QCMspringInitializr.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.QCMspringInitializr.model.Category;
import com.example.QCMspringInitializr.model.QuizCard;
import com.example.QCMspringInitializr.repository.CategoryRepository;
import com.example.QCMspringInitializr.repository.QuizCardRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(CategoryRepository catRepo, QuizCardRepository cardRepo) {
        return args -> {
            if (catRepo.count() == 0) {
                System.out.println("🛠️ Création du contenu pédagogique...");

                // 1. Thème Java
                Category java = catRepo.save(new Category("Java Programming"));
                
                // Question LIBRE
                cardRepo.save(new QuizCard("FREE", "C'est quoi un JDK ?", "Java Development Kit", null, java));
                
                // Question QCM
                cardRepo.save(new QuizCard("QCM", "Quelle version est Long Term Support ?", "Java 17", 
                    List.of("Java 15", "Java 16", "Java 17", "Java 19"), java));

                // 2. Thème Cyber
                Category cyber = catRepo.save(new Category("Cybersécurité Orange"));
                
                cardRepo.save(new QuizCard("QCM", "Que signifie l'acronyme SOC ?", "Security Operations Center", 
                    List.of("System On Chip", "Security Operations Center", "Social Online Center", "Secure Open Code"), cyber));

                System.out.println("✅ Base de données prête pour le test !");
            }
        };
    }
}