package com.example.HW20251203.repository;

import com.example.HW20251203.dto.AuthorDTO;
import com.example.HW20251203.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    Author getAuthorById(Long id);

    void deleteAll();

    List<Author> findAuthorsByEmail(String email);

    List<Author> findAuthorsByEmailOrderByAgeDesc(String email);

    List<Author> findAuthorsByCountry(String country);

    List<Author> findAuthorsByCountryOrderByAgeDesc(String country);

    List<Author> findAuthorsByFirstNameOrLastName(String firstName, String lastName);

    List<Author> findAuthorsByFirstNameOrLastNameOrderByAgeDesc(String firstName, String lastName);

    List<Author> findAuthorsByAgeGreaterThan(Integer age);

    List<Author> findAuthorsByAgeBetween(Integer ageFrom, Integer ageTo);

    List<Author> findTop3ByOrderByAgeDesc();
}