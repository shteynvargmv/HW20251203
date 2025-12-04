package com.example.HW20251203.repository;

import com.example.HW20251203.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Book getBookById(Long id);

    void deleteAll();

    List<Book> findBooksByTitle(String title);

    List<Book> findBooksByPriceGreaterThan(Double price);

    List<Book> findBooksByPublishedYearBetween(Integer yearFrom, Integer yearTo);

    List<Book> findBooksByAuthorId(Long id);

    List<Book> findBooksByPagesLessThan(Integer pages);

    List<Book> findBooksByTitleContaining(String word);

}
