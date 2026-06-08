package org.indivaragroup.jdt17.task9.runner;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.task9.model.Book;
import org.indivaragroup.jdt17.task9.service.BookService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LibraryRunnerApplication implements ApplicationRunner {

    private final BookService bookService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("===================== TASK 9 =========================");

        // add book
        bookService.addBook(new Book("1", "Bean Creation", 20));
        bookService.addBook(new Book("2", "Dependency Injection", 20));
        bookService.addBook(new Book("3", "Component Scan", 10));
        bookService.addBook(new Book("4", "Bean Scope", 10));
        bookService.addBook(new Book("5", "Bean Lifecycle", 10));
        bookService.addBook(new Book("6", "Service Layer Design", 15));
        bookService.addBook(new Book("7", "Code Readibility", 15));

        System.out.println();

        // show all book
        bookService.getAllBooks();

        System.out.println();

        // find book by id
        bookService.getBookById("2");
        System.out.println("======================================================");
        System.out.println();
        System.out.println();

    }
}
