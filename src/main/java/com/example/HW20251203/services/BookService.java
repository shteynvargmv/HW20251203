package com.example.HW20251203.services;

import com.example.HW20251203.dto.BookDTO;
import com.example.HW20251203.entity.Book;

import java.util.List;

public interface BookService {
    BookDTO add(BookDTO bookDTO);

    List<BookDTO> generate(Integer count);

    List<BookDTO> findBooksByTitle(String title);

    List<BookDTO> findBooksByPriceGreaterThan(Double price);

    List<BookDTO> findBooksByPublishedYearBetween(Integer yearFrom, Integer yearTo);

    List<BookDTO> findBooksByAuthorId(Long id);

    List<BookDTO> findBooksByPagesLessThan(Integer pages);

    List<BookDTO> findBooksByTitleContaining(String word);
}
