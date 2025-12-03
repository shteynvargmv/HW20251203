package com.example.HW20251203.services;

import com.example.HW20251203.dto.AuthorDTO;
import com.example.HW20251203.entity.Author;

import java.util.List;

public interface AuthorService {

    AuthorDTO add(AuthorDTO authorDTO);
    List<AuthorDTO> generate(Integer count);
    List<AuthorDTO> findAuthorsByEmail(String email);
    List<AuthorDTO> findAuthorsByEmailOrderByAgeDesc(String email);
    List<AuthorDTO> findAuthorsByFirstNameOrLastName(String name);
    List<AuthorDTO> findAuthorsByFirstNameOrLastNameOrderByAgeDesc(String name);
    List<AuthorDTO> findAuthorsByCountry(String country);
    List<AuthorDTO> findAuthorsByCountryOrderByAgeDesc(String country);
    List<AuthorDTO> findAuthorsByAgeGreaterThan(Integer age);
    List<AuthorDTO> findAuthorsByAgeBetween(Integer ageFrom, Integer ageTo);
    List<AuthorDTO> findTop3ByOrderByAgeDesc();
}

