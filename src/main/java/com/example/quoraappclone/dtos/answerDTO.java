package com.example.quoraappclone.dtos;

import lombok.Data;

@Data
public class answerDTO {
    private Long id;
    private String content;
    private Long questionId;
    private Long userId;


}
