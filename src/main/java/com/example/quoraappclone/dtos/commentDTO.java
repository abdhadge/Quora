package com.example.quoraappclone.dtos;

import lombok.Data;

@Data
public class commentDTO {
    private Long id;
    private String content;
    private Long answerId;
    private Long parentCommentId;
}
