package com.example.productapi.service;

import com.example.productapi.dto.ProductRequest;
import com.example.productapi.dto.ProductResponse;
import com.example.productapi.exception.InvalidQuantityException;
import com.example.productapi.exception.ResourceNotFoundException;
import com.example.productapi.model.Product;
import com.example.productapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    /** Quantité maximale autorisée (exercice 2). */
    static final int MAX_QUANTITY = 1000;

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponse createProduct(ProductRequest request) {
        checkQuantity(request.quantity());
        Product product = new Product();
        applyRequest(product, request);
        return mapToResponse(repository.save(product));
    }

    public List<ProductResponse> getAllProducts() {
        return repository.findAll().stream().map(this::mapToResponse).toList();
    }

    public ProductResponse getProductById(Long id) {
        return mapToResponse(findOrThrow(id));
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = findOrThrow(id);
        checkQuantity(request.quantity());
        applyRequest(product, request);
        return mapToResponse(repository.save(product));
    }

    public void deleteProduct(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    /** Exercice 1 : recherche par nom. */
    public List<ProductResponse> searchByName(String name) {
        return repository.findByNameContaining(name).stream().map(this::mapToResponse).toList();
    }

    private Product findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id: " + id));
    }

    private void checkQuantity(Integer quantity) {
        if (quantity != null && quantity > MAX_QUANTITY) {
            throw new InvalidQuantityException(
                    "La quantité ne peut pas dépasser " + MAX_QUANTITY + " (reçu : " + quantity + ")");
        }
    }

    private void applyRequest(Product product, ProductRequest request) {
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
    }

    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(),
                product.getPrice(), product.getQuantity());
    }
}
