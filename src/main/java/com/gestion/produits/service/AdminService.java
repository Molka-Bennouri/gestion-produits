package com.gestion.produits.service;

import com.gestion.produits.model.Admin;
import com.gestion.produits.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    @Autowired
    private AdminRepository adminRepository;

    public boolean authenticate(String username, String email, String password) {
        Admin admin = adminRepository.findByUsernameAndEmail(username, email);
        if (admin != null) {
            return admin.getPassword().trim().equals(password.trim());
        }
        return false;
    }

}
