package com.example.quoraappclone.controllers;

import com.example.quoraappclone.dtos.questionDTO;
import com.example.quoraappclone.models.Question;
import com.example.quoraappclone.services.questionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/questions")
public class QuestionController {

    @Autowired
    private questionService questionservice;

    @GetMapping
    public List<Question> getAllQuestions(@RequestParam int page, @RequestParam int size) {
        return questionService.getQuestions( page, size);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id){
        Optional<Question> question = questionservice.getQuestionById(id);
        return question.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping
    public Question createQuestion(@RequestBody questionDTO questiondto){
        return questionservice.createQuestion(questiondto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        questionservice.deleteQuestion(id);
        return ResponseEntity.noContent().build();

    }
}
