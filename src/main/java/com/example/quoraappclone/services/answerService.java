package com.example.quoraappclone.services;

import com.example.quoraappclone.dtos.answerDTO;
import com.example.quoraappclone.models.Answer;
import com.example.quoraappclone.models.Question;
import com.example.quoraappclone.models.User;
import com.example.quoraappclone.repository.answerRepository;
import com.example.quoraappclone.repository.questionRepository;
import com.example.quoraappclone.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Service
public class answerService {

    @Autowired
    private answerRepository answerRepository;
    @Autowired
    private questionRepository questionRepository;
    @Autowired
    private userRepository userRepository;

    public List<Answer> getAnswersByQuestionId(Long questionId, int page, int size) {
        return (List<Answer>) answerRepository.findByQuestionId(questionId, PageRequest.of(page,size)).getContent();
    }


    public Optional<Answer> getAnswerById(Long Id) {
        return answerRepository.findById(Id);
    }
    public void deleteAnswer(Long id) {
        answerRepository.deleteById(id);
    }

    public Answer createAnswer(answerDTO answerdto) {
        Answer answer = new Answer();
        answer.setContent(answerdto.getContent());

        Optional<Question> question = questionRepository.findById(answerdto.getQuestionId());
        question.ifPresent(answer::setQuestion);

        Optional<User> user = userRepository.findById(answerdto.getUserId());
        user.ifPresent(answer::setUser);

        return answerRepository.save(answer);

    }
}
