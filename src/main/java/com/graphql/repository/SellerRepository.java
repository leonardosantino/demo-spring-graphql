package com.graphql.repository;

import com.graphql.domain.model.Product;
import com.graphql.domain.model.Seller;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public record SellerRepository(
) {
    static Map<String, Seller> sellers = new HashMap<>();

    public Seller save(Seller seller) {
        sellers.put(seller.id(), seller);
        return seller;
    }

    public Seller findById(String id) {
        return sellers.get(id);
    }

    public Collection<Seller> findAll() {
        return sellers.values();
    }

    public List<Product> findProducts(String id) {
        System.out.println("SellerRepository.findProducts");
        return sellers.get(id).products();
    }
}
