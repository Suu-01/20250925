package com.du.test2.domain;

import lombok.Data;

@Data
public class Book {
    private Long id;
    private String title;
    private String author;
    private String genre;
}
