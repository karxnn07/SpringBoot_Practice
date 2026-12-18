package com.example.filterDemo.service;

import com.example.filterDemo.dto.Student;
import com.example.filterDemo.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDto createStudent(Student student) {

        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(student.getName());
        responseDto.setMessage("Student is saved successfully!!");

        return responseDto;
    }
}
