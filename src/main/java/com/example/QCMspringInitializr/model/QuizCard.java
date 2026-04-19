package com.example.QCMspringInitializr.model;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "quiz_cards")
@Getter @Setter
@NoArgsConstructor
public class QuizCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // "FREE" ou "QCM"
    private String question;
    private String answer; // La bonne réponse

    @ElementCollection // Crée une table automatique pour les 4 choix du QCM
    private List<String> options;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Constructeur pratique pour l'initialisation
    public QuizCard(String type, String question, String answer, List<String> options, Category category) {
        this.type = type;
        this.question = question;
        this.answer = answer;
        this.options = options;
        this.category = category;
    }
}