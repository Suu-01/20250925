package com.du.test2.domain;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private Long bookId;
    private String writer;
    private String content;
    private LocalDateTime createdAt;
}
