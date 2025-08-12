package com.hexaware.Mapping.manytomanyUni;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {

    @Id
    private int authorId;
    private String name;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "author_novel",
        joinColumns = @JoinColumn(name = "author_id"),
        inverseJoinColumns = @JoinColumn(name = "novel_id")
    )
    private Set<Novel> novels = new HashSet<>();

    public Author() {}

    public Author(int authorId, String name) {
        this.authorId = authorId;
        this.name = name;
    }

    // Getters and Setters

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Novel> getNovels() {
        return novels;
    }

    public void setNovels(Set<Novel> novels) {
        this.novels = novels;
    }

    @Override
    public String toString() {
        return "Author [authorId=" + authorId + ", name=" + name + "]";
    }
}
