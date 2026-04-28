package com.student.managementstudent.service;

import com.student.managementstudent.model.Book;

import com.student.managementstudent.reponsitory.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookReponsitory;

    public BookService(BookRepository bookRepository){
        this.bookReponsitory= bookRepository;
    }
    public List<Book>getAllBooks(){
        return bookReponsitory.findAll();
    }
    public void addBook(Book book){
        bookReponsitory.save(book);
    }

    public void updateBook(Book book){
        bookReponsitory.update(book);
    }
    public void deleteBook(Long id){
        bookReponsitory.delete(id);
    }
    public List<Book>searchBooks(String keyword){
        return bookReponsitory.search(keyword);
    }
}
