package com.example.CrudDtoDemo.Service;

import com.example.CrudDtoDemo.Entity.Student;
import com.example.CrudDtoDemo.Repository.StudentRepository;
import com.example.CrudDtoDemo.dto.CreateStudentRequestDto;
import com.example.CrudDtoDemo.dto.CreateStudentResponseDto;
import com.example.CrudDtoDemo.dto.UpdateStudentRequestDto;
import com.example.CrudDtoDemo.dto.UpdateStudentResponseDto;
import com.example.CrudDtoDemo.exception.DuplicateResourceException;
import com.example.CrudDtoDemo.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto) {
        Student student = mapToEntity(studentReqDto);

        if(emailExists(student)) {
            throw new DuplicateResourceException("Student with email "
                    + student.getEmail() + " already exists");
        }
        Student studentResp = studentRepository.save(student);

        return mapToCreateDto(studentResp);
    }

    public CreateStudentResponseDto getStudent(Long id) {
//        Optional<Student>
        Student studentResp = studentRepository.
                findById(id).
                orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id + " not found"));

//        if (studentResp.isPresent()) {
//            return mapToCreateDto(studentResp.get());
//        }
//        return null;

//        return mapToCreateDto(studentResp.get());

        return mapToCreateDto(studentResp);

    }

    public List<CreateStudentResponseDto> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream()
                .map(this::mapToCreateDto).toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) {
        Student existingStudent = studentRepository.
                findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(String.valueOf(LocalDateTime.now()));

        Student savedStudent = studentRepository.save(existingStudent);

        return mapToUpdateDto(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository.
                findById(id).
                orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id + " not found"));

        studentRepository.delete(studentToBeDeleted);
    }

    public void deleteStudentSoftly(Long id) {
        Student studentToBeDeleted = studentRepository.
                findByIdAndDeletedIsFalse(id).
                orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id + " not found"));

        studentToBeDeleted.setDeleted(true);
        studentRepository.save(studentToBeDeleted);
    }

    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setCreatedAt(LocalDateTime.now().toString());
        student.setUpdatedAt(LocalDateTime.now().toString());

        student.setDeleted(false);
        return student;
    }

    private CreateStudentResponseDto mapToCreateDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student saved successfully!!");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();

        responseDto.setName(student.getName());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setId(student.getId());
        responseDto.setAge(student.getAge());
        responseDto.setSubject(student.getSubject());
        responseDto.setUpdatedAt(String.valueOf(LocalDateTime.now()));
        responseDto.setMessage("Student updated successfully!!");

        return responseDto;
    }

    private boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }
}