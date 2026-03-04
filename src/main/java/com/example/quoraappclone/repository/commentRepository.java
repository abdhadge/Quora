package com.example.quoraappclone.repository;

import com.example.quoraappclone.models.Comment;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface commentRepository extends JpaRepository<Comment, Long> {

    Page<Comment> findByAnswerId(Long answerId, Limit limit);

    Page<Comment> findByParentCommentId(Long parentCommentId, Limit limit);
}
