package com.example.bookdemo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "book")
public class Book {

    @Id
    private int bookId;

    private String title;
    private String category;
    private String author;
    private int copies;
    private int price;

    public Book() {
    }

    public Book(int bookId, String title,String author, String category,int price, int copies) {
        this.bookId = bookId;
        this.title=title;
        this.author=author;
        this.category=category;
        this.price=price;
        this.copies=copies;
    }

    public int getId() {
        return bookId;
    }

    public void setId(int bookId) {
        this.bookId=bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title=title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author=author;
    }
    public String getCat() {
        return category;
    }

    public void setCat(String category) {
        this.category=category;
    }
    public int getPrice() {
        return price;
    }

    public void setCopies(int copies) {
        this.copies=copies;
    }
    public int getCopies() {
        return copies;
    }

    public void setPrice(int price) {
        this.price=price;
    }

}