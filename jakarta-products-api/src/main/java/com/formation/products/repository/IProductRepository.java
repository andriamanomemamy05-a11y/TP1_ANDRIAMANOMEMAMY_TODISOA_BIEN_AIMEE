package com.formation.products.repository;

import com.formation.products.model.Product;
import java.util.List;
import java.util.Optional;

public interface IProductRepository {

    // Crée ou met à jour un produit
    Product save(Product product);

    // Recherche un produit par son ID
    Optional<Product> findById(String id);

    // Retourne tous les produits
    List<Product> findAll();

    // Retourne les produits filtrés par catégorie
    List<Product> findByCategory(String category);

    // Supprime un produit par ID
    void delete(String id);

    // Vérifie si un produit existe
    boolean exists(String id);

    // Compte le nombre total de produits
    long count();
}
