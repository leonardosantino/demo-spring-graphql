package com.graphql.resolver;

import com.graphql.domain.model.Product;
import com.graphql.domain.model.Seller;
import com.graphql.domain.input.SellerInput;
import com.graphql.repository.ProductRepository;
import com.graphql.repository.SellerRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.Collection;
import java.util.List;

@Controller
public class SellerResolver {
    private final SellerRepository repository;
    private final ProductRepository productRepository;

    public SellerResolver(SellerRepository repository, ProductRepository productRepository) {
        this.repository = repository;
        this.productRepository = productRepository;
    }

    @MutationMapping
    public Seller saveSeller(@Argument SellerInput input) {
        return repository.save(input.toSeller());
    }

    @QueryMapping
    public Seller findSellerById(@Argument String id) {
        return repository.findById(id);
    }

    @QueryMapping
    public Collection<Seller> findSellers() {
        return repository.findAll();
    }

    @SchemaMapping
    public List<Product> products(Seller seller) {
        return productRepository.findBySellerId(seller.id());
    }
}
