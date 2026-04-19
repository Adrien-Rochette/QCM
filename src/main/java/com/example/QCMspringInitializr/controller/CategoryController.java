package com.example.QCMspringInitializr.controller;

import com.example.QCMspringInitializr.model.Category;
import com.example.QCMspringInitializr.model.QuizCard;
import com.example.QCMspringInitializr.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*") 
public class CategoryController {

    private final CategoryRepository repository;

    public CategoryController(CategoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Category> getAll() {
        return repository.findAll();
    }

    // ✅ La méthode est maintenant BIEN à l'intérieur de la classe
    @GetMapping("/{id}/cards")
    public List<QuizCard> getCardsByCategoryId(@PathVariable Long id) {
        return repository.findById(id)
                .map(Category::getCards)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable"));
    }
}