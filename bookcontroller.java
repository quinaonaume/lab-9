package com.quinao.graphql_example.controller;

import com.quinao.graphql_example.BookService;
import com.quinao.graphql_example.dto.NewBookDto;
import com.quinao.graphql_example.entity.Author;
import com.quinao.graphql_example.entity.Book;
import com.quinao.graphql_example.repository.BookRepository;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;


// http://localhost:8080/graphql
@Controller
@AllArgsConstructor
public class BookController {
    private final BookService service;
    private final BookRepository bookRepository;

    @QueryMapping
    public List<Book> allBooks() {
        return service.findAllBooks();
    }

    @QueryMapping
    public Book bookById(@Argument Long id) {
        return service.findById(id);
    }

    @MutationMapping("addBookUsingInputType")
    public Book addBook(@Argument NewBookDto newBook) {
        return service.addBook(newBook);
    }

    @MutationMapping
    public Book updateBook(
            @Argument Long bookId,
            @Argument NewBookDto updatedBook
    ) {
        service.updateBook(bookId, updatedBook);
        return service.findById(bookId);
    }

    @MutationMapping
    public String deleteBook(@Argument @NonNull Long id) {
        return service.deleteBookById(id) ? "Book removed" : "Failed to remove book";
    }

    @QueryMapping
    public List<Book> findByAuthor(@Argument AuthorDto author) {
        var a = new Author(author.id(), author.name(), new ArrayList<>());
        return bookRepository.findByAuthor(a);
    }

    record AuthorDto (Long id, String name){}
}
