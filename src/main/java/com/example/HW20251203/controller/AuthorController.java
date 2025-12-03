package com.example.HW20251203.controller;

import com.example.HW20251203.dto.AuthorDTO;
import com.example.HW20251203.services.AuthorService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;


@RestController
@RequestMapping("/api/author")
public class AuthorController {
    @Autowired
    private AuthorService authorServiceImpl;

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody AuthorDTO authorDTO) {
        AuthorDTO created = authorServiceImpl.add(authorDTO);
        if (created != null) {
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/generate/{count}")
    public ResponseEntity<?> generate(@PathVariable(name = "count") Integer count) {
        List<AuthorDTO> authors = authorServiceImpl.generate(count);
        if (authors != null && authors.size() == count) {
            return new ResponseEntity<>(authors, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/find")
    public ResponseEntity<?> find(@RequestParam(required = false) @Size(min = 1) String email,
                                  @RequestParam(required = false) @Size(min = 1) String country,
                                  @RequestParam(required = false) @Size(min = 1) String name) {

        if ((email != null && country == null && name == null) ||
                (country != null && email == null && name == null) ||
                (name != null && email == null && country == null)) {

            if (email != null) {
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByEmail(email);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            } else if (country != null) {
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByCountry(country);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            } else { //name != null
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByFirstNameOrLastName(name);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            }

        } else {
            return new ResponseEntity<>(new HashMap<>() {{
                put("error", "Укажите email, name или country");
            }}, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/find/age")
    public ResponseEntity<?> findByAge(@RequestParam @Positive Integer ageFrom,
                                       @RequestParam(required = false) @Positive @Max(value = 130) Integer ageTo) {

        if (ageTo != null) {
            List<AuthorDTO> authors = authorServiceImpl.findAuthorsByAgeBetween(ageFrom, ageTo);
            if (authors != null && !authors.isEmpty()) {
                return new ResponseEntity<>(authors, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } else {
            List<AuthorDTO> authors = authorServiceImpl.findAuthorsByAgeGreaterThan(ageFrom);
            if (authors != null && !authors.isEmpty()) {
                return new ResponseEntity<>(authors, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }
    }

    @GetMapping("/find&sort")
    public ResponseEntity<?> findAndSort(@RequestParam(required = false) @Size(min = 1) String email,
                                         @RequestParam(required = false) @Size(min = 1) String country,
                                         @RequestParam(required = false) @Size(min = 1) String name) {

        if ((email != null && country == null && name == null) ||
                (country != null && email == null && name == null) ||
                (name != null && email == null && country == null)) {

            if (email != null) {
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByEmailOrderByAgeDesc(email);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            } else if (country != null) {
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByCountryOrderByAgeDesc(country);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            } else { //name != null
                List<AuthorDTO> authors = authorServiceImpl.findAuthorsByFirstNameOrLastNameOrderByAgeDesc(name);
                if (authors != null && !authors.isEmpty()) {
                    return new ResponseEntity<>(authors, HttpStatus.OK);
                } else {
                    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
            }

        } else {
            return new ResponseEntity<>(new HashMap<>() {{
                put("error", "Укажите email, name или country");
            }}, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/top3&sort")
    public ResponseEntity<?> top3AndSort() {
        List<AuthorDTO> authors = authorServiceImpl.findTop3ByOrderByAgeDesc();
        if (authors != null && !authors.isEmpty()) {
            return new ResponseEntity<>(authors, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

