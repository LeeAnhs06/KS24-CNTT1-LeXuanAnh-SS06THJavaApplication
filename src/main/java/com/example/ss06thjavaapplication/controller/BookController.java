package com.example.ss06thjavaapplication.controller;


import com.example.ss06thjavaapplication.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class BookController {

    private List<Book> sampleBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Clean Code", " Martin", 280000));
        books.add(new Book(2, "Effective Java", "Bloch", 350000));
        books.add(new Book(3, "Design Patterns", "GoF", 420000));
        books.add(new Book(4, "Refactoring", "Martin    ", 310000));
        return books;
    }

    @RequestMapping("/books")
    public String getBooks(Model model) {
        model.addAttribute("books", sampleBooks());
        return "book-list";
    }

    @RequestMapping("/books/{id}")
    public String getBookDetail(@PathVariable int id, Model model) {
        Optional<Book> selectedBook = sampleBooks()
                .stream()
                .filter(book -> book.getId() == id)
                .findFirst();

        if (selectedBook.isEmpty()) {
            model.addAttribute("bookId", id);
            return "book-not-found";
        }

        model.addAttribute("book", selectedBook.get());
        return "book-detail";
    }

}








