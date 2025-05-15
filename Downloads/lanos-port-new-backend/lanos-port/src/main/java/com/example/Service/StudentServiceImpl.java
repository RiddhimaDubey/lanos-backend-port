package com.example.Service;

import com.example.DTO.StudentDTO;
import com.example.Entity.Student;
import com.example.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    private StudentDTO mapToDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getStudent_name(),
                student.getEmail_address(),
                student.getPhone_number(),
                student.getEducational_qualification(),
                student.getCourse(),
                student.getYear_of_passing(),
                student.getArea_of_interest(),
                student.getAdd_info()
        );
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isPresent()) {
            return mapToDTO(studentOpt.get());
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

   
}
