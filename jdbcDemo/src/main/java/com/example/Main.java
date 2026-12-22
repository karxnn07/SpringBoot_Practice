package com.example;

import com.example.model.Student;
import com.example.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();

        //studentRepository.createStudent(new Student("Shubham", "chikuu@gmail.com", 21));

//        studentRepository.updateStudent(
//                new Student("Raju", "raju@gmail.com", 26), 8L);

        //studentRepository.deleteStudent(9L);

        studentRepository.getStudent();

    }
}