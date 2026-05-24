package com.it211_ss08_01.service;

import com.it211_ss08_01.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void stockIn(String sku,
                        Integer quantity,
                        String username,
                        String role) {

        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Product not found");
        }
    }

    public void stockOut(String sku,
                         Integer quantity,
                         String username,
                         String role) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Not enough stock or product not found"
            );
        }
    }

    public String inspectInventory(String username,
                                   String role) {

        return "Inventory inspected";
    }

    public void deleteProduct(Long id,
                              String username,
                              String role) {

        productRepository.deleteById(id);
    }
}