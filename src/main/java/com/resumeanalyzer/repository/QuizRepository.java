package com.resumeanalyzer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.resumeanalyzer.model.QuizQuestion;

public interface QuizRepository extends JpaRepository<QuizQuestion, Long> {

    @Query(
        value = "SELECT * FROM quiz_questions " +
                "WHERE role = ?1 " +
                "ORDER BY RAND() LIMIT 10",
        nativeQuery = true
    )
    List<QuizQuestion> findRandomQuestions(String role);
}