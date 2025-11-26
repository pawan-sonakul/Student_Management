package com.pawan.StudentManagement.controller;

import com.pawan.StudentManagement.dto.StudentRequestDto;
import com.pawan.StudentManagement.dto.StudentResponseDto;
import com.pawan.StudentManagement.service.StudentService;
import com.pawan.StudentManagement.service.impl.StudentServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentServiceImpl studentService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> registerStudent(@RequestBody @Valid StudentRequestDto studentRequestDto) {
        StudentResponseDto response = studentService.registerStudent(studentRequestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        List<StudentResponseDto> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable String id) {
        StudentResponseDto response = studentService.findStudentById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<StudentResponseDto> updateStudent(@PathVariable String id, @RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto updated = studentService.updateStudent(studentRequestDto, id);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
