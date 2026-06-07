package com.nalanda.library.service;

import com.nalanda.library.model.Book;
import com.nalanda.library.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);
    @Autowired
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;}

    public Book addBook(Book book) {
        book.setAvailable(true);
        return bookRepository.save(book);}

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book issueBook(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        if (book.isAvailable()) {
            book.setAvailable(true);
            bookRepository.save(book);
        } else {
            throw new RuntimeException("Book already issued");
        }
        return book;
    }
}