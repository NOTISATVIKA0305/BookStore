package com.example.BookStore.service;

import com.example.BookStore.entity.Book;
import com.example.BookStore.entity.MyBookList;
import com.example.BookStore.repository.MyBookRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyBookService {
    @Autowired
    private MyBookRespository myBookRespository;
    public void  saveMyBooks(MyBookList bookList){
        myBookRespository.save(bookList);

    }
    public List<MyBookList> getAllBooks(){
        return myBookRespository.findAll();

    }
    public void deleteById(int id){
        myBookRespository.deleteById(id);

    }
}
