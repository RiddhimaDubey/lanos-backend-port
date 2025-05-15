package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.InstituteDTO;
import com.example.Service.InstituteService;

@RestController
@RequestMapping("/institutes")
public class InstituteController {

    @Autowired
    private InstituteService instituteService;

    @GetMapping("/{id}")
    public InstituteDTO getInstituteById(@PathVariable Long id) {
        return instituteService.getInstituteById(id);
    }

    @GetMapping
    public List<InstituteDTO> getAllInstitutes() {
        return instituteService.getAllInstitutes();
    }
}
