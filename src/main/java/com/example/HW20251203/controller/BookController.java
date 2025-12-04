package com.example.HW20251203.controller;

import com.example.HW20251203.dto.BookDTO;
import com.example.HW20251203.services.BookService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.Range;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {
    @Autowired
    private BookService bookServiceImpl;

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody BookDTO bookDTO) {
        BookDTO created = bookServiceImpl.add(bookDTO);
        if (created != null) {
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/generate/{count}")
    public ResponseEntity<?> generate(@PathVariable(name = "count") Integer count) {
        List<BookDTO> books = bookServiceImpl.generate(count);
        if (books != null && books.size() == count) {
            return new ResponseEntity<>(books, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/find")
    public ResponseEntity<?> find(@RequestParam @NotEmpty String title) {
        List<BookDTO> books = bookServiceImpl.findBooksByTitle(title);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/find/greater")
    public ResponseEntity<?> findByPriceGreaterThan(@RequestParam @NotNull @Positive Double price) {
        List<BookDTO> books = bookServiceImpl.findBooksByPriceGreaterThan(price);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/find/published")
    public ResponseEntity<?> findByPriceGreaterThan(
            @RequestParam @NotNull @Range(min=1900,max=9999) Integer yearFrom,
            @RequestParam @NotNull @Range(min=1900,max=9999) Integer yearTo) {

        List<BookDTO> books = bookServiceImpl.findBooksByPublishedYearBetween(yearFrom,yearTo);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/find/author/{id}")
    public ResponseEntity<?> findByAuthorId(
            @PathVariable @NotNull @Positive Long id) {

        List<BookDTO> books = bookServiceImpl.findBooksByAuthorId(id);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/find/less")
    public ResponseEntity<?> findByPagesLessThan(
            @RequestParam @NotNull @Positive Integer pages) {

        List<BookDTO> books = bookServiceImpl.findBooksByPagesLessThan(pages);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/find/contains")
    public ResponseEntity<?> findByTitleContaining(
            @RequestParam @NotEmpty String title) {

        List<BookDTO> books = bookServiceImpl.findBooksByTitleContaining(title);
        if (books != null && !books.isEmpty()) {
            return new ResponseEntity<>(books, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
