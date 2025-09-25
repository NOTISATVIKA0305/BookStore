package com.example.BookStore.service;


import com.example.BookStore.entity.Book;
import com.example.BookStore.repository.BookRespositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRespositry bookRespositry;
    public void save(Book b){
        bookRespositry.save(b);
    }
    public List<Book> getAllBooks(){
        return bookRespositry.findAll();

    }
    public Book getBookById(int id){
        return bookRespositry.findById(id).get();

    }
    public void deleteById(int id){
        bookRespositry.deleteById(id);
    }
}
