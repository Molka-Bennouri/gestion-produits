package com.gestion.produits.service;

import com.gestion.produits.model.Product;
import com.gestion.produits.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Liste tous les produits
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Ajouter un produit
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Mettre à jour un produit
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }

    // Supprimer un produit
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // Chercher un produit par ID
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    // Rechercher produits par catégorie
    public List<Product> searchProduct(String keyword) {
        return productRepository.findByCategoryContainingIgnoreCase(keyword);
    }
}