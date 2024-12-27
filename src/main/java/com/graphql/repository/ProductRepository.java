package com.graphql.repository;

import com.graphql.domain.model.Product;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public record ProductRepository(
) {
    private static final Map<String, Product> products = new HashMap<>();

    public Product save(Product product) {
        products.put(product.id(), product);
        return product;
    }

    public Product findById(String id) {
        return products.get(id);
    }

    public Collection<Product> findAll() {
        return products.values();
    }

    public List<Product> findBySellerId(String id) {
        return products.values().stream()
                .filter(product -> product.seller().id().equals(id)).toList();
    }

    public boolean deleteById(String id) {
        products.remove(id);
        return true;
    }
}
