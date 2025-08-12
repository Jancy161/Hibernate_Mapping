package com.hexaware.Mapping.manytomanyBi;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {

    @Id
    private int courseId;
    private String title;

    @ManyToMany(mappedBy = "courses")
    private Set<User> users = new HashSet<>();

    public Course() {}

    public Course(int courseId, String title) {
        this.courseId = courseId;
        this.title = title;
    }

    // Getters & Setters
    public int getCourseId() {
        return courseId;
    }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Set<User> getUsers() {
        return users;
    }
    public void setUsers(Set<User> users) {
        this.users = users;
    }
}
