package com.example.AopDemo.service;

import com.example.AopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student createStudent(Student student) {
        System.out.println("Student saved!");
        return student;
    }
}
