package com.student.managementstudent.controller;

import com.student.managementstudent.model.Book;
import com.student.managementstudent.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService=bookService;
    }
    @GetMapping
    public String listBooks(Model model){
        model.addAttribute("books",bookService.getAllBooks());
        return "book-list";
    }

    @GetMapping("/new")
    public String showForm(Model model){
        model.addAttribute("book",new Book());
        return "book-form";
    }
    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book")Book book){
        bookService.addBook(book);
        return "redirect:/books";
    }
    @PostMapping("/update")
    public String updateBook(@ModelAttribute("book")Book book){
        bookService.updateBook(book);
        return "redicect:/books";
    }
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return "redicect:/books";
    }
    @GetMapping("/search")
    public String searchBooks(@RequestParam String keyword,Model model){
        model.addAttribute("books",bookService.searchBooks(keyword));
        return "book-list";
    }
}
