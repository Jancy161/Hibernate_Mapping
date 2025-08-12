package com.hexaware.Mapping.onetomanyBi;


import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Library {

    @Id
    private int libraryId;
    private String libraryName;

    @OneToMany(mappedBy = "library", cascade = CascadeType.ALL)
    private Set<Book> books = new HashSet<>();

    public int getLibraryId() {
        return libraryId;
    }
    public void setLibraryId(int libraryId) {
        this.libraryId = libraryId;
    }
    public String getLibraryName() {
        return libraryName;
    }
    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
    }
    public Set<Book> getBooks() {
        return books;
    }
    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    // Add book helper method
    public void addBook(Book book) {
        book.setLibrary(this); // bidirectional setting
        this.books.add(book);
    }
}
