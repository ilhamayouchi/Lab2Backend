package com.example.productapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiApplicationTests {

    @Autowired
    private MockMvc mvc;

    private static final String VALID = """
            {"name":"Ordinateur Portable","description":"Laptop 15 pouces","price":1200.50,"quantity":10}
            """;

    @Test
    void createReturns201() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(VALID))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Ordinateur Portable"));
    }

    @Test
    void createWithoutNameReturns400() throws Exception {
        String body = "{\"price\":10,\"quantity\":1}";
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("Le nom est obligatoire"));
    }

    @Test
    void quantityOver1000Returns400() throws Exception {
        String body = "{\"name\":\"X\",\"price\":10,\"quantity\":1001}";
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }

    @Test
    void unknownIdReturns404() throws Exception {
        mvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void searchByNameWorks() throws Exception {
        mvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content(VALID))
                .andExpect(status().isCreated());
        mvc.perform(get("/api/products/search").param("name", "portable"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Ordinateur Portable"));
    }
}
