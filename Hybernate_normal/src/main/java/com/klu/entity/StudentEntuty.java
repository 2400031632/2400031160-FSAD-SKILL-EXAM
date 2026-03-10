package com.klu.entity;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="students")

public class StudentEntuty {
	@Id
    private int id;
    private String name;

    // Default constructor (required by JPA)
    public StudentEntuty() {
        super();
    }

    // Parameterized constructor
    public StudentEntuty(int id, String name) {
        super();
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

}
