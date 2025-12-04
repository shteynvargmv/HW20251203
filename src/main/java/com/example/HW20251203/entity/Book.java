package com.example.HW20251203.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название книги должно быть указано")
    private String title;

    private String isbn;

    @NotNull
    @Range(min=1900, max=9999)
    private Integer publishedYear;

    @NotNull
    @Column(scale=2)
    private Double price;

    @NotNull
    @Min(value=1)
    private Integer pages;

    @ManyToOne
    @JoinColumn(name="author_id", referencedColumnName = "id")
    private Author author;

    public Book() {
    }

    public Book(Long id, String title, String isbn, Integer publishedYear, Double price, Integer pages, Author author) {
        this.id = id;
        this.title = title;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.price = price;
        this.pages = pages;
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getPages() {
        return pages;
    }

    public Author getAuthor() {
        return author;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
