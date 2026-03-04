package com.example.quoraappclone.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Data
@Entity
public class Question extends baseModel {
    private String content;
    private String title;

    @ManyToMany
    @JoinTable(
        name = "question_tags",
        joinColumns = @jakarta.persistence.JoinColumn(name = "question_id"),
        inverseJoinColumns = @jakarta.persistence.JoinColumn(name = "tag_id")
    )
    private Set<Tag> tags;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
