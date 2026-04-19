package com.example.QCMspringInitializr.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType; // 🚩 Très important pour pouvoir utiliser List<>
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(name = "categories")
@Getter @Setter 
@NoArgsConstructor 
public class Category {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    // ✅ On a rentré la liste à l'intérieur de la classe !
    // mappedBy="category" fait référence au nom du champ dans QuizCard.java
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<QuizCard> cards;

    public Category(String name) {
        this.name = name;
    }
}