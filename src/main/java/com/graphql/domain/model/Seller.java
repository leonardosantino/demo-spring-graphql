package com.graphql.domain.model;

import java.util.List;

public record Seller(
        String id,
        String name,
        List<Product> products
) {

}
