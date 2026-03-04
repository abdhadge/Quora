package com.example.quoraappclone.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Entity
@Data

public class Comment extends baseModel {
    private String content;

    @ManyToOne
    @JoinTable(name = "answer_id")
    private Answer answer;

    @ManyToOne
    @JoinTable(name = "parent_comment_id")
    private Comment parentComment;

    @OneToMany
    @JoinTable(name = "parentComments")
    private Set<Comment> replies;

    @ManyToMany
    @JoinTable(
            name = "comment_likes",
            joinColumns = @JoinColumn(name = "comment_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> likedBy;

}
