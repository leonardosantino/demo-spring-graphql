package com.graphql.domain.model;

import java.util.List;

public record Product(
        String id,
        String name,
        double price,
        List<String> tags,
        Seller seller
) {

}
