package com.kshrd.book.dto;

import lombok.Data;

@Data
public class BookRequestDto {
    private String title;
    private Double price;
    private Long authorId;
}
