package com.example.QCMspringInitializr.repository;

import com.example.QCMspringInitializr.model.QuizCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizCardRepository extends JpaRepository<QuizCard, Long> {
}