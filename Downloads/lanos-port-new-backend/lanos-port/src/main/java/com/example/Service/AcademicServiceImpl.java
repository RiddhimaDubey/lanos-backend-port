package com.example.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.AcademicDTO;
import com.example.Entity.Academics;
import com.example.Repository.AcademicRepository;

@Service
public class AcademicServiceImpl implements AcademicService {

    @Autowired
    private AcademicRepository academicRepository;

    private AcademicDTO mapToDTO(Academics academics) {
        return new AcademicDTO(
                academics.getId(),
                academics.getInstitute_name(),
                academics.getContact_person_name(),
                academics.getEmail_address(),
                academics.getPhone_number(),
                academics.getInstitute_type(),
                academics.getCity(),
                academics.getInstitution_size(),
                academics.getArea_of_interest(),
                academics.getAdd_info()
        );
    }

    @Override
    public AcademicDTO getAcademicById(Long id) {
        Optional<Academics> academicsOpt = academicRepository.findById(id);
        if (academicsOpt.isPresent()) {
            return mapToDTO(academicsOpt.get());
        } else {
            throw new RuntimeException("Academic not found with id: " + id);
        }
    }

    @Override
    public List<AcademicDTO> getAllAcademics() {
        List<Academics> academicsList = academicRepository.findAll();
        return academicsList.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

 

   
}
