package com.nalanda.library.controller;

import com.nalanda.library.model.Book;
import com.nalanda.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    public BookService repository;
    @PostMapping
    public ResponseEntity<?> createBook(@RequestBody Book book){
        Book result = repository.addBook(book);
        return ResponseEntity.ok().body(result);
    }
    @GetMapping
    public ResponseEntity<List<Book>> getAll(){
        return ResponseEntity.ok(repository.getAllBooks());
    }

    @GetMapping("/issue/{id}")
    public ResponseEntity<?> issueBook(@PathVariable Long id){
        Book result = repository.issueBook(id);
        return ResponseEntity.ok(result);

    }
}
