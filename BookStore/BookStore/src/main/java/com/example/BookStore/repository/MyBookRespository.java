package com.example.BookStore.repository;

import com.example.BookStore.entity.MyBookList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MyBookRespository extends JpaRepository<MyBookList,Integer> {
}
