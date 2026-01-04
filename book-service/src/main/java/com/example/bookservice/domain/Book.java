package com.example.bookservice.domain;

import jakarta.persistence.*;

/**
 * Entité représentant un livre dans le système.
 */
@Entity
@Table(name = "book")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_title")
    private String bookTitle; // Renamed from title

    @Column(name = "writer_name")
    private String writerName; // Renamed from author

    private int stock;

    public Book() {
    }

    public Book(String bookTitle, String writerName, int stock) {
        this.bookTitle = bookTitle;
        this.writerName = writerName;
        this.stock = stock;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getWriterName() {
        return writerName;
    }

    public void setWriterName(String writerName) {
        this.writerName = writerName;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void decrementStock() {
        if (stock <= 0)
            throw new IllegalStateException("Plus d’exemplaires");
        stock--;
    }
}
