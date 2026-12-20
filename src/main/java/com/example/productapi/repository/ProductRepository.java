package com.example.productapi.repository;

import com.example.productapi.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductRepository {

    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idGenerator.getAndIncrement());
        }
        products.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findAll() {
        List<Product> all = new ArrayList<>(products.values());
        all.sort(Comparator.comparing(Product::getId));
        return all;
    }

    /** Exercice 1 : recherche par nom (contient, insensible à la casse). */
    public List<Product> findByNameContaining(String name) {
        String needle = name.toLowerCase(Locale.ROOT);
        return findAll().stream()
                .filter(p -> p.getName() != null && p.getName().toLowerCase(Locale.ROOT).contains(needle))
                .toList();
    }

    public void deleteById(Long id) {
        products.remove(id);
    }
}
