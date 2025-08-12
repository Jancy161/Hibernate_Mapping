package com.hexaware.Mapping.onetomanyUni;

import javax.persistence.Entity;
import javax.persistence.Id;


import java.util.List;

import javax.persistence.*;

@Entity
public class Teacher {

    @Id
    private int tId;
    private String name;
    private String major;
    
    public Teacher() {}
    public Teacher(int tId, String name, String major, List<Student> students) {
		super();
		this.tId = tId;
		this.name = name;
		this.major = major;
		this.students = students;
	}

	

    @OneToMany( cascade = CascadeType.ALL)
    @JoinColumn(name = "teacher_id")
    private List<Student> students;

    // Getters and Setters

    public int gettId() {
        return tId;
    }

    public void settId(int tId) {
        this.tId = tId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Teacher [tId=" + tId + ", name=" + name + ", major=" + major + "]";
    }
}
