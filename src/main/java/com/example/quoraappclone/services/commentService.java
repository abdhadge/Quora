package com.example.quoraappclone.services;

import com.example.quoraappclone.dtos.commentDTO;
import com.example.quoraappclone.models.Answer;
import com.example.quoraappclone.models.Comment;
import com.example.quoraappclone.repository.answerRepository;
import com.example.quoraappclone.repository.commentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class  commentService {
    @Autowired
    private commentRepository commentRepository;
    @Autowired
    private answerRepository answerRepository;

    public List<Comment> getCommentsByAnswerId(Long answerId,int page, int size) {
        return commentRepository.findByAnswerId(answerId, PageRequest.of(page, size).toLimit()).getContent();
    }

    public List<Comment> getRepliesByCommentId(Long CommentId, int page, int size) {
        return commentRepository.findByParentCommentId(CommentId, PageRequest.of(page, size).toLimit()).getContent();
    }

    public Optional<Comment> getCommentById(Long id) {
        return commentRepository.findById(id);
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

    public Comment createComment(commentDTO commentdto) {
        Comment comment = new Comment();
        comment.setContent(commentdto.getContent());

        Optional<Answer> answer = answerRepository.findById(commentdto.getAnswerId());
        answer.ifPresent(comment::setAnswer);

        if (commentdto.getParentCommentId() != null) {
            Optional<Comment> parentComment = commentRepository.findById(commentdto.getParentCommentId());
            parentComment.ifPresent(comment::setParentComment);
        }

        return commentRepository.save(comment);
    }
}
