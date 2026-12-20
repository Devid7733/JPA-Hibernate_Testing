package com.kshrd.book.service.impl;

import com.kshrd.book.dto.AuthorRequestDto;
import com.kshrd.book.entity.Author;
import com.kshrd.book.repository.AuthorRepository;
import com.kshrd.book.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    @Transactional
    @Override
    public Author createAuthor(AuthorRequestDto dto) {
        Author author = new Author(dto.getName(), dto.getEmail());
    return authorRepository.save(author);
    }
}
