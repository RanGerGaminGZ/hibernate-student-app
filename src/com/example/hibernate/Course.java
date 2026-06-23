package com.example.hibernate;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date dob;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;

    public Course() {}

    public Course(int id, String name, Date dob) {
        this.id = id;
        this.name = name;
        this.dob = dob;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Date getDob() { return dob; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDob(Date dob) { this.dob = dob; }
}