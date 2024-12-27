package com.graphql.domain.input;

import com.graphql.domain.model.Product;
import com.graphql.domain.model.Seller;

import java.util.List;
import java.util.UUID;


public record ProductInput(
        String name,
        double price,
        List<String> tags,
        Seller seller
) {
    public Product toProduct() {
        return new Product(UUID.randomUUID().toString(), name, price, tags, seller);
    }
}
