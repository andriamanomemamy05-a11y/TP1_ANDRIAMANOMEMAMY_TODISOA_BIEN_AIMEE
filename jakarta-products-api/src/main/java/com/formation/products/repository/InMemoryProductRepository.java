package com.formation.products.repository;

import com.formation.products.model.Product;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@ApplicationScoped  // Cette annotation rend cette classe singleton dans toute l'application
public class InMemoryProductRepository implements IProductRepository {

    // Stockage en mémoire des produits, thread-safe grâce à ConcurrentHashMap
    private final Map<String, Product> products = new ConcurrentHashMap<>();

    // Constructeur : initialisation avec quelques produits de test
    public InMemoryProductRepository() {
        save(new Product("Ordinateur Portable", new BigDecimal("1200.00"), "Électronique", 10));
        save(new Product("Chaise", new BigDecimal("150.00"), "Mobilier", 25));
        save(new Product("Smartphone", new BigDecimal("800.00"), "Électronique", 15));
    }

    @Override
    public Product save(Product product) {
        // Création si l'ID est null ou vide
        if (product.getId() == null || product.getId().isEmpty()) {
            product.setId(UUID.randomUUID().toString());
        }
        // Mise à jour si l'ID existe déjà
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public List<Product> findByCategory(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String id) {
        products.remove(id);
    }

    @Override
    public boolean exists(String id) {
        return products.containsKey(id);
    }

    @Override
    public long count() {
        return products.size();
    }
}
