package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.AcademicDTO;
import com.example.Service.AcademicService;

@RestController
@RequestMapping("/academics")
public class AcademicsController {

    @Autowired
    private AcademicService academicService;

    @GetMapping("/{id}")
    public ResponseEntity<AcademicDTO> getAcademicById(@PathVariable Long id) {
        AcademicDTO academicDTO = academicService.getAcademicById(id);
        return ResponseEntity.ok(academicDTO);
    }

    @GetMapping
    public ResponseEntity<List<AcademicDTO>> getAllAcademics() {
        List<AcademicDTO> academics = academicService.getAllAcademics();
        return ResponseEntity.ok(academics);
    }
}
