package com.vikash.library.book;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Book findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    public Book create(BookRequest request) {
        if (repository.existsByIsbn(request.isbn())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A book with this ISBN already exists");
        }
        return repository.save(new Book(request.title(), request.author(), request.isbn()));
    }

    @Transactional
    public Book update(Long id, BookRequest request) {
        Book book = findById(id);
        if (!book.getIsbn().equals(request.isbn()) && repository.existsByIsbn(request.isbn())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A book with this ISBN already exists");
        }
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setIsbn(request.isbn());
        return book;
    }

    @Transactional
    public Book changeIssueStatus(Long id, boolean issue) {
        Book book = findById(id);
        if (book.isIssued() == issue) {
            String message = issue ? "Book is already issued" : "Book is not currently issued";
            throw new ResponseStatusException(HttpStatus.CONFLICT, message);
        }
        book.setIssued(issue);
        return book;
    }

    public void delete(Long id) {
        Book book = findById(id);
        if (book.isIssued()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Return the book before deleting it");
        }
        repository.delete(book);
    }
}
