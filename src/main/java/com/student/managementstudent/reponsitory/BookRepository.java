package com.student.managementstudent.reponsitory;

import com.student.managementstudent.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Repository
public class BookRepository {
    final List<Book> books= new ArrayList<>();
    private Long nextId = 1L;
    public List<Book> findAll(){
        return books;
    }
    public Optional <Book> findById(Long id){
        return books.stream().filter(b->b.getId().equals(id)).findFirst();
    }
    public void save(Book book){
        book.setId(nextId++);
        books.add(book);
    }
    public void delete(Long id){
        books.removeIf(b->b.getId().equals(id));
    }
    public List<Book> search (String keyword){
        String lower = keyword.toLowerCase();
        return books.stream()
                .filter(b->b.getTitle().toLowerCase().contains(lower)
                    || b.getAuthor().toLowerCase().contains(lower)
                ).toList();
    }
    public void update (Book book){
        findById(book.getId()).ifPresent(b->{
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setIsbn(book.getIsbn());
            b.setPublicationYear(book.getPublicationYear());
            b.setPrice(book.getPrice());
        });
    }
}
