package com.gestion.produits.repository;

import com.gestion.produits.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // Méthode pour chercher par catégorie (remplace searchProduct)
    List<Product> findByCategoryContainingIgnoreCase(String keyword);
}