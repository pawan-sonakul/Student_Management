package com.pawan.StudentManagement.service;

import com.pawan.StudentManagement.dto.StudentRequestDto;
import com.pawan.StudentManagement.dto.StudentResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    StudentResponseDto registerStudent(StudentRequestDto studentRequestDto);

    List<StudentResponseDto> getAllStudents();

    StudentResponseDto updateStudent(StudentRequestDto studentRequestDto, String id);

    void deleteStudent(String id);

    StudentResponseDto findStudentById(String id);

//    StudentResponseDto updateStudent(StudentRequestDto studentRequestDto, String id);
}
