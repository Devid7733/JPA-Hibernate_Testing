package com.kshrd.book.service;

import com.kshrd.book.dto.AuthorRequestDto;
import com.kshrd.book.entity.Author;

public interface AuthorService {

    Author createAuthor(AuthorRequestDto dto);


}
