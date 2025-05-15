package com.example.Service;

import java.util.List;

import com.example.DTO.StudentDTO;

public interface StudentService {
    StudentDTO getStudentById(Long id);
    List<StudentDTO> getAllStudents();
 
}
