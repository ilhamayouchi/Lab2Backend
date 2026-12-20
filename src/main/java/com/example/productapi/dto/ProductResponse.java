package com.example.productapi.dto;

import java.math.BigDecimal;

/** DTO de sortie. Record Java : exercice 3. */
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity
) {
}
