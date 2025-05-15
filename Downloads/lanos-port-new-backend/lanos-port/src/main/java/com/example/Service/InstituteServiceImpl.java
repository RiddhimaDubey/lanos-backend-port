package com.example.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.InstituteDTO;
import com.example.Entity.Institute;
import com.example.Repository.InstituteRepository;

@Service
public class InstituteServiceImpl implements InstituteService {

    @Autowired
    private InstituteRepository instituteRepository;

    private InstituteDTO mapToDTO(Institute institute) {
        return new InstituteDTO(
                institute.getId(),
                institute.getInstituteName(),
                institute.getContactPersonName(),
                institute.getEmailAddress(),
                institute.getPhoneNumber(),
                institute.getInstitutionType(),
                institute.getAreaOfInterest(),
                institute.getAddInfo()
        );
    }

 
    @Override
    public InstituteDTO getInstituteById(Long id) {
        Optional<Institute> instituteOpt = instituteRepository.findById(id);
        if (instituteOpt.isPresent()) {
            return mapToDTO(instituteOpt.get());
        } else {
            throw new RuntimeException("Institute not found with id: " + id);
        }
    }

    @Override
    public List<InstituteDTO> getAllInstitutes() {
        List<Institute> institutes = instituteRepository.findAll();
        return institutes.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    
}
