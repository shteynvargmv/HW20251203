package com.example.HW20251203.services.impl;

import com.example.HW20251203.dto.BookDTO;
import com.example.HW20251203.entity.Author;
import com.example.HW20251203.entity.Book;
import com.example.HW20251203.repository.AuthorRepository;
import com.example.HW20251203.repository.BookRepository;
import com.example.HW20251203.services.BookService;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private Faker fakerData;

    public BookServiceImpl(BookRepository bookRepository,
                           AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    private BookDTO convertToDTO(Book book) {
        return new BookDTO(book.getId(), book.getTitle(), book.getIsbn(), book.getPublishedYear(), book.getPages(), book.getPrice(), book.getAuthor().getId());
    }

    private Book convertToEntity(BookDTO bookDTO) {
        Author author = authorRepository.getAuthorById(bookDTO.getAuthorId());
        if (author != null) {
            return new Book(bookDTO.getId(), bookDTO.getTitle(), bookDTO.getIsbn(), bookDTO.getPublishedYear(), bookDTO.getPrice(), bookDTO.getPages(), author);
        } else {
            return null;
        }
    }

    @Override
    public BookDTO add(BookDTO bookDTO) {
        Book book = this.convertToEntity(bookDTO);
        if (book != null) {
            Book bookNew = bookRepository.save(book);

            if (bookNew != null) {
                return this.convertToDTO(bookRepository.getBookById(bookNew.getId()));
            }
        }
        return null;
    }

    @Override
    public List<BookDTO> generate(Integer count) {
        if (bookRepository.count() == 0 && authorRepository.count() != 0) {

            List<Author> authors = authorRepository.findAll();

            List<BookDTO> books = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                Book book = new Book();

                book.setTitle(fakerData.book().title());
                book.setIsbn(fakerData.code().isbn13());
                book.setPublishedYear(fakerData.number().numberBetween(1900, LocalDate.now().getYear()));
                book.setPrice(fakerData.number().randomDouble(2, 1, 100000));
                book.setPages(fakerData.number().numberBetween(1, 1000));
                int index = i % authors.size();
                book.setAuthor(authors.get(index));

                Book bookNew = bookRepository.save(book);
                if (bookNew == null) {
                    bookRepository.deleteAll();
                    return null;
                } else {
                    books.add(this.convertToDTO(bookRepository.getBookById(bookNew.getId())));
                }
            }
            return books;
        } else {
            return null;
        }
    }

    @Override
    public List<BookDTO> findBooksByTitle(String title) {
        return bookRepository.findBooksByTitle(title).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<BookDTO> findBooksByPriceGreaterThan(Double price) {
        return bookRepository.findBooksByPriceGreaterThan(price).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<BookDTO> findBooksByPublishedYearBetween(Integer yearFrom, Integer yearTo) {
        return bookRepository.findBooksByPublishedYearBetween(yearFrom,yearTo).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<BookDTO> findBooksByAuthorId(Long id) {
        return bookRepository.findBooksByAuthorId(id).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<BookDTO> findBooksByPagesLessThan(Integer pages) {
        return bookRepository.findBooksByPagesLessThan(pages).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<BookDTO> findBooksByTitleContaining(String word) {
        return bookRepository.findBooksByTitleContaining(word).stream().map(this::convertToDTO).toList();
    }
}
