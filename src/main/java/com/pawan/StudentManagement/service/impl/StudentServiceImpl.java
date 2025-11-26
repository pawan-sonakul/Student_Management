package com.pawan.StudentManagement.service.impl;

import com.pawan.StudentManagement.dto.StudentRequestDto;
import com.pawan.StudentManagement.dto.StudentResponseDto;
import com.pawan.StudentManagement.entity.Student;
import com.pawan.StudentManagement.repository.StudentRepository;
import com.pawan.StudentManagement.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentResponseDto registerStudent(StudentRequestDto studentRequestDto) {
        Student student = new Student();
        student.setEmail(studentRequestDto.getEmail());
        student.setName(studentRequestDto.getName());
        student.setPassword(studentRequestDto.getPassword());

        Student saved = studentRepository.save(student);

        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setEmail(saved.getEmail());
        studentResponseDto.setName(saved.getName());
        studentResponseDto.setId(saved.getId());

        return studentResponseDto;
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        List<Student> studentList = studentRepository.findAll();

        return studentList.stream()
                .map(student -> {
                    StudentResponseDto dto = new StudentResponseDto();
                    dto.setId(student.getId());
                    dto.setName(student.getName());
                    dto.setEmail(student.getEmail());
                    return dto;
                })
                .toList();
    }

    @Override
    public StudentResponseDto updateStudent(StudentRequestDto studentRequestDto, String id) {
        Student student = studentRepository.findById(id).orElseThrow();
        if(studentRequestDto.getEmail() != null) {
            student.setEmail(studentRequestDto.getEmail());
        }

        if(studentRequestDto.getName() != null) {
            student.setName(studentRequestDto.getName());
        }

        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setName(studentRequestDto.getName());
        studentResponseDto.setEmail(studentRequestDto.getEmail());

        return studentResponseDto;
    }

    @Override
    public void deleteStudent(String id) {
        Student student = studentRepository.findById(id).orElseThrow();
        studentRepository.delete(student);
    }

    @Override
    public StudentResponseDto findStudentById(String id) {
        Student student = studentRepository.findById(id).orElseThrow();

        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setId(student.getId());

        return studentResponseDto;
    }
}
