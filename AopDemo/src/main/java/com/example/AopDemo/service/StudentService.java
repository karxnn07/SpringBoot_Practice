package com.example.AopDemo.service;

import com.example.AopDemo.annotation.TrackExecutionTime;
import com.example.AopDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @TrackExecutionTime(
            warnAfter = 2000,
            operation = "Creating new student"
    )
    public Student createStudent(Student student) {
        System.out.println("Student saved!");
        return student;
    }

    @TrackExecutionTime(
            warnAfter = 1500,
            operation = "Get student Data"
    )
    public String getStudent(String s) {
        try {
            Thread.sleep(2000);
        }
        catch (Exception e) {}

        System.out.println(s);
        return s;
    }

    public int dummyMethod() {
        return 0;
    }
}
