package com.example.CrudDtoDemo.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {

    @NotBlank(message = "Name cannot be empty/null/blank")
    @Size(min = 2, max = 60, message = "Student name must be 2 to 60 characters long")
    private String name;

    @NotNull(message = "Age can't be null")
    @Min(value = 18, message = "Age should be 18 or above")
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Email is not valid")
    private String email;
    private Integer rollNo;

    @NotBlank(message = "Please enter the subject")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
