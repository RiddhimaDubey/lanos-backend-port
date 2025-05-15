package com.example.Service;

import java.util.List;

import com.example.DTO.InstituteDTO;

public interface InstituteService {

    InstituteDTO getInstituteById(Long id);
    List<InstituteDTO> getAllInstitutes();
  
}
