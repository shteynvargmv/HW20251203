package com.example.HW20251203.services.impl;

import com.example.HW20251203.dto.AuthorDTO;
import com.example.HW20251203.entity.Author;
import com.example.HW20251203.repository.AuthorRepository;
import com.example.HW20251203.services.AuthorService;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private Faker fakerData;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    private AuthorDTO convertToDTO(Author author) {
        return new AuthorDTO(author.getId(), author.getFirstName(), author.getLastName(), author.getEmail(), author.getAge(), author.getCountry());
    }

    private Author convertToEntity(AuthorDTO authorDTO) {
        return new Author(authorDTO.getId(), authorDTO.getFirstName(), authorDTO.getLastName(), authorDTO.getEmail(), authorDTO.getAge(), authorDTO.getCountry());
    }

    @Override
    public AuthorDTO add(AuthorDTO authorDTO) {
        Author author = this.convertToEntity(authorDTO);
//        Author author = new Author();
//        author.setFirstName(authorDTO.getFirstName());
//        author.setLastName(authorDTO.getLastName());
//        author.setEmail(authorDTO.getEmail());
//        author.setAge(authorDTO.getAge());
//        author.setCountry(authorDTO.getCountry());

        Author authorNew = authorRepository.save(author);

        if (authorNew != null) {
            return this.convertToDTO(authorRepository.getAuthorById(authorNew.getId()));
        }
        return null;
    }

    @Override
    public List<AuthorDTO> generate(Integer count) {

        if (authorRepository.count() == 0) {
            List<AuthorDTO> authors = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                Author author = new Author();
                author.setFirstName(fakerData.name().firstName());
                author.setLastName(fakerData.name().lastName());
                author.setAge(fakerData.number().numberBetween(1, 130));
                author.setEmail(fakerData.internet().emailAddress());
                author.setCountry(fakerData.country().name());
                Author authorNew = authorRepository.save(author);
                if (authorNew == null) {
                    authorRepository.deleteAll();
                    return null;
                } else {
                    authors.add(this.convertToDTO(authorRepository.getAuthorById(authorNew.getId())));
                }
            }
            return authors;
        } else {
            return null;
        }
    }

    @Override
    public List<AuthorDTO> findAuthorsByCountry(String country) {
        return authorRepository.findAuthorsByCountry(country).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByCountryOrderByAgeDesc(String country) {
        return authorRepository.findAuthorsByCountryOrderByAgeDesc(country).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByEmail(String email) {
        return authorRepository.findAuthorsByEmail(email).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByEmailOrderByAgeDesc(String email) {
        return authorRepository.findAuthorsByEmailOrderByAgeDesc(email).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByFirstNameOrLastName(String name) {
        return authorRepository.findAuthorsByFirstNameOrLastName(name, name).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByFirstNameOrLastNameOrderByAgeDesc(String name) {
        return authorRepository.findAuthorsByFirstNameOrLastNameOrderByAgeDesc(name, name).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findTop3ByOrderByAgeDesc() {
        return authorRepository.findTop3ByOrderByAgeDesc().stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByAgeBetween(Integer ageFrom, Integer ageTo) {
        return authorRepository.findAuthorsByAgeBetween(ageFrom, ageTo).stream().map(this::convertToDTO).toList();
    }

    @Override
    public List<AuthorDTO> findAuthorsByAgeGreaterThan(Integer age) {
        return authorRepository.findAuthorsByAgeGreaterThan(age).stream().map(this::convertToDTO).toList();
    }
}

