package com.hexaware.Mapping.onetomanyBi;



import javax.persistence.*;

@Entity
public class Book {

    @Id
    private int bookId;
    private String title;
    private String author;

    @ManyToOne
    @JoinColumn(name = "library_id")
    private Library library;

    public int getBookId() {
        return bookId;
    }
    public void setBookId(int bookId) {
        this.bookId = bookId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public Library getLibrary() {
        return library;
    }
    public void setLibrary(Library library) {
        this.library = library;
    }
}

