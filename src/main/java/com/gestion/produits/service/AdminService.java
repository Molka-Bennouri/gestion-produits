package com.gestion.produits.service;

import com.gestion.produits.model.Admin;
import com.gestion.produits.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public boolean authenticate(String email, String password) {

        System.out.println("EMAIL RECEIVED = [" + email + "]");
        System.out.println("PASSWORD RECEIVED = [" + password + "]");

        Admin admin = adminRepository.findByEmail(email);

        System.out.println("ADMIN FOUND = " + admin);

        if (admin == null) {
            return false;
        }

        System.out.println("PASSWORD IN DB = [" + admin.getPassword() + "]");

        return admin.getPassword().trim().equals(password.trim());
    }
}
