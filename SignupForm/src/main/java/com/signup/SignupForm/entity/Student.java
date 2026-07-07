package com.signup.SignupForm.entity;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    private int id ;
    private String name;
    private int marks;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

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

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                ", gender=" + gender +
                '}';
    }

    public Student(int id, String name, int marks, Gender gender) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.gender = gender;
    }

    public Student(){

    }
}
