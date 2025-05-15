package com.example.Service;

import java.util.List;

import com.example.DTO.AcademicDTO;

public interface AcademicService {
    AcademicDTO getAcademicById(Long id);
    List<AcademicDTO> getAllAcademics();
    
}
