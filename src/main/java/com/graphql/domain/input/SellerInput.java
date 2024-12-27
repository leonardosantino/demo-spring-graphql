package com.graphql.domain.input;

import com.graphql.domain.model.Seller;

import java.util.UUID;

import static java.util.Collections.emptyList;

public record SellerInput(
        String name
) {

    public Seller toSeller() {
        return new Seller(UUID.randomUUID().toString(), name, emptyList());
    }
}
