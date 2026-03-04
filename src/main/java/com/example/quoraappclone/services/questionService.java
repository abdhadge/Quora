package com.example.quoraappclone.services;

import com.example.quoraappclone.dtos.questionDTO;
import com.example.quoraappclone.models.Question;
import com.example.quoraappclone.models.Tag;
import com.example.quoraappclone.models.User;
import com.example.quoraappclone.repository.questionRepository;
import com.example.quoraappclone.repository.tagRepository;
import com.example.quoraappclone.repository.userRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class questionService {

    private  userRepository userRepository;
    private questionRepository questionRepository;
    private tagRepository tagRepository;

    public static List<Question> getQuestions(int page, int size) {
        return null;
    }

    public void setRepositories(userRepository userRepository, questionRepository questionRepository, tagRepository tagRepository) {
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.tagRepository = tagRepository;
    }
    public void deleteAllQuestionsByUserId(long userId) {
        questionRepository.deleteById(userId);
    }

    public List<Question> getAllQuestions(int offset, int limit) {
        return questionRepository.findAll(PageRequest.of(offset, limit)).getContent();
    }

    public Optional<Question> getQuestionById(long id) {
        return questionRepository.findById(id);
    }

    public Question createQuestion(questionDTO questiondto) {
        Question question = new Question();
        question.setTitle(questiondto.getTitle());
        question.setContent(questiondto.getContent());

        Optional<User> user = userRepository.findById(questiondto.getUserId());
        user.ifPresent(question::setUser);
        Set<Tag> tags= questiondto.getTagIds().stream()

                .map(tagId -> tagRepository.findById(tagId))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(java.util.stream.Collectors.toSet());
        question.setTags(tags);

        return  questionRepository.save(question);
    }




}
