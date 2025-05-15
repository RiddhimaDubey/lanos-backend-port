package com.example.Service;

import com.example.DTO.AdminDTO;
import com.example.Entity.Admin;
import com.example.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    private AdminDTO mapToDTO(Admin admin) {
        return new AdminDTO(
                admin.getId(),
                admin.getName(),
                admin.getEmail(),
                admin.getPhone(),
                admin.getPassword(),
                admin.getConfirmPassword()
        );
    }

    private Admin mapToEntity(AdminDTO adminDTO) {
        Admin admin = new Admin();
        admin.setId(adminDTO.getId());
        admin.setName(adminDTO.getName());
        admin.setEmail(adminDTO.getEmail());
        admin.setPhone(adminDTO.getPhone());
        admin.setPassword(adminDTO.getPassword());
        admin.setConfirmPassword(adminDTO.getConfirmPassword());
        return admin;
    }

    @Override
    public AdminDTO createAdmin(AdminDTO adminDTO) {
        Admin admin = mapToEntity(adminDTO);
        Admin savedAdmin = adminRepository.save(admin);
        return mapToDTO(savedAdmin);
    }

    @Override
    public AdminDTO getAdminById(Long id) {
        Optional<Admin> adminOpt = adminRepository.findById(id);
        if (adminOpt.isPresent()) {
            return mapToDTO(adminOpt.get());
        } else {
            throw new RuntimeException("Admin not found with id: " + id);
        }
    }

    @Override
    public List<AdminDTO> getAllAdmins() {
        List<Admin> admins = adminRepository.findAll();
        return admins.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public AdminDTO updateAdmin(Long id, AdminDTO adminDTO) {
        Optional<Admin> adminOpt = adminRepository.findById(id);
        if (adminOpt.isPresent()) {
            Admin adminToUpdate = adminOpt.get();
            adminToUpdate.setName(adminDTO.getName());
            adminToUpdate.setEmail(adminDTO.getEmail());
            adminToUpdate.setPhone(adminDTO.getPhone());
            adminToUpdate.setPassword(adminDTO.getPassword());
            adminToUpdate.setConfirmPassword(adminDTO.getConfirmPassword());
            Admin updatedAdmin = adminRepository.save(adminToUpdate);
            return mapToDTO(updatedAdmin);
        } else {
            throw new RuntimeException("Admin not found with id: " + id);
        }
    }

    @Override
    public void deleteAdmin(Long id) {
        if (adminRepository.existsById(id)) {
            adminRepository.deleteById(id);
        } else {
            throw new RuntimeException("Admin not found with id: " + id);
        }
    }
}
