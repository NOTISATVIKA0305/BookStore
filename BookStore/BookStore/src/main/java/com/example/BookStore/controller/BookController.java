package com.example.BookStore.controller;

import com.example.BookStore.entity.Book;
import com.example.BookStore.entity.MyBookList;
import com.example.BookStore.service.BookService;
import com.example.BookStore.service.MyBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class BookController {
    @Autowired
    private BookService service;
    @Autowired
    private MyBookService MyBookservice;
    @GetMapping("/")
    public String home(){
        return "home";
    }
    @GetMapping("/book_registration")
    public String bookRegistration(){
        return "bookRegistration";
    }
    @GetMapping("/available_books")
    public ModelAndView availableBooks(){
       List<Book> list= service.getAllBooks();
        return new ModelAndView("availableBooks","books",list);
    }
    @GetMapping("/my_books")
    public String myBooks(Model m){
            List<MyBookList> li = MyBookservice.getAllBooks();
            System.out.println(li);
        m.addAttribute("books", li);
        return "myBooks";
    }
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book b){
        System.out.println("Name: " + b.getName());
        System.out.println("Author: " + b.getAuthor());
        System.out.println("Price: " + b.getPrice());
        service.save(b);
        return "redirect:/available_books";
    }
    @RequestMapping("/myList/{id}")
    public String getMyList(@PathVariable("id") int id){
        Book b=service.getBookById(id);
        MyBookList myBookList=new MyBookList(b.getId(),b.getName(),b.getAuthor(),b.getPrice());
        MyBookservice.saveMyBooks(myBookList);
        return "redirect:/my_books";
    }
    @RequestMapping("/myBook/delete/{id}")
    public String delete(@PathVariable("id") int id){
        MyBookservice.deleteById(id);
        return "redirect:/my_books";
    }
    @RequestMapping("/myList/delete/{id}")
    public String bookDelete(@PathVariable("id") int id){
        service.deleteById(id);
        return "redirect:/available_books";
    }
    @RequestMapping("/myList/edit/{id}")
    public String editBook(@PathVariable("id") int id ,Model m1){
        Book editbook=service.getBookById(id);
        m1.addAttribute(editbook);
        return "editBook";
    }

}
