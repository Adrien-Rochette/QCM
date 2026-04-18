package com.example.QCMspringInitializr.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "quiz_cards")
@Getter @Setter
@NoArgsConstructor
public class QuizCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String question;

    @Column(nullable = false)
    private String answer;

    @ManyToOne // Plusieurs cartes pour une seule catégorie
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public QuizCard(String question, String answer, Category category) {
        this.question = question;
        this.answer = answer;
        this.category = category;
    }
}