package org.indivaragroup.jdt17.task9.repository;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.task9.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;

@Repository
public class BookRepository {

    private final Collection<Book> books = new ArrayList<>();

    // add
    public void save(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        books.add(book);
    }

    // findById
    public Book findById(String idBook) {
        if (idBook == null) {
            throw new IllegalArgumentException("Book id cannot be null");
        }
        return books.stream().filter(book -> book.getIdBook().equals(idBook)).findFirst().orElse(null);
    }

    // getAllBooks
    public Collection<Book> findAll() {
        return books;
    }

    // getAllScore
    public Integer scoreCount(){
        return books.stream().mapToInt(Book::getScoreBook).sum();
    }

}
