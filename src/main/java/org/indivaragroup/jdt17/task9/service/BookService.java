package org.indivaragroup.jdt17.task9.service;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.task9.model.Book;
import org.indivaragroup.jdt17.task9.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    // addBook
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        bookRepository.save(book);
    }

    // findBookById
    public void getBookById(String idBook) {
        if (idBook == null) {
            throw new IllegalArgumentException("Book id cannot be null");
        }
        System.out.println("Getting book by id " + idBook);
        System.out.println(bookRepository.findById(idBook).toString());;
    }

    // getAllBooks
    public void getAllBooks() {

        System.out.println("=============== Library =====================");

        System.out.printf("%-5s %-25s %-10s%n", "No", "Criteria", "Score");

        System.out.println("---------------------------------------------");

        bookRepository.findAll().forEach(book ->
                System.out.printf("%-5s %-25s %-10d%n", book.getIdBook(), book.getTitleBook(), book.getScoreBook()));

        System.out.println("Total score :" + getScoreTotal().toString());
    }

    public Integer getScoreTotal(){
        return bookRepository.scoreCount();
    }

}
