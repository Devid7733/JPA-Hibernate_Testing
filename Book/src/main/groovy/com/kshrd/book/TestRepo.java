package com.kshrd.book;

import com.kshrd.book.entity.Author;
import com.kshrd.book.entity.Book;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TestRepo extends JpaRepository<Author,Long> {
//    @EntityGraph(attributePaths = {"books"})
//    @Query("select a from Arthor a")
//    List<Arthor> findAllAuthorWillBooks();
}
