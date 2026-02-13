package com.formation.products.service;

import com.formation.products.model.Product;
import com.formation.products.repository.IProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ApplicationScoped  // Singleton pour toute l'application
public class ProductService {

    @Inject  // Injection de l'interface
    private IProductRepository productRepository;

    // Crée un produit avec validation basique
    public Product createProduct(Product product) {
        if (product.getName() == null || product.getName().isEmpty()) {
            throw new IllegalArgumentException("Le nom du produit ne peut pas être vide.");
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le prix du produit doit être positif.");
        }
        return productRepository.save(product);
    }

    // Récupère un produit par ID
    public Optional<Product> getProduct(String id) {
        return productRepository.findById(id);
    }

    // Liste tous les produits
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Liste les produits par catégorie
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // Met à jour un produit existant
    public Product updateProduct(String id, Product updatedProduct) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Produit introuvable pour l'ID: " + id);
        }
        Product product = existing.get();

        // Mise à jour des champs
        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setCategory(updatedProduct.getCategory());
        product.setStock(updatedProduct.getStock());

        return productRepository.save(product);
    }

    // Supprime un produit
    public void deleteProduct(String id) {
        if (!productRepository.exists(id)) {
            throw new IllegalArgumentException("Produit introuvable pour l'ID: " + id);
        }
        productRepository.delete(id);
    }

    // Ajuste le stock d’un produit
    public void updateStock(String id, int quantity) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Produit introuvable pour l'ID: " + id);
        }
        Product product = existing.get();
        product.setStock(quantity);
        productRepository.save(product);
    }
}
