package com.example.simplecrud;

public class Book {
    private final Integer id;
    private final String title;
    private final String author;
    private final int year;

    public Book(Integer id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
}
