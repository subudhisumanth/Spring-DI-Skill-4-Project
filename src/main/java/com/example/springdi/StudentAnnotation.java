
package com.example.springdi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentAnnotation {

    @Value("102")
    private int studentId;

    @Value("Rahul")
    private String name;

    @Value("B.Tech CSE")
    private String course;

    @Value("3rd Year")
    private String year;

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Year: " + year);
    }
}
