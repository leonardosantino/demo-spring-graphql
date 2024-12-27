package com.graphql.resolver;

import com.graphql.domain.model.Product;
import com.graphql.domain.input.ProductInput;
import com.graphql.domain.model.Seller;
import com.graphql.repository.ProductRepository;
import com.graphql.repository.SellerRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.Collection;

@Controller
public class ProductResolver {
    private final ProductRepository repository;
    private final SellerRepository sellerRepository;

    public ProductResolver(ProductRepository repository, SellerRepository sellerRepository) {
        this.repository = repository;
        this.sellerRepository = sellerRepository;
    }

    @MutationMapping
    public Product saveProduct(@Argument ProductInput input) {
        return repository.save(input.toProduct());
    }

    @QueryMapping
    public Product findProductById(@Argument String id) {
        return repository.findById(id);
    }

    @QueryMapping
    public Collection<Product> findProducts() {
        return repository.findAll();
    }

    @MutationMapping
    public boolean deleteProductById(@Argument String id) {
        return repository.deleteById(id);
    }

    @SchemaMapping
    public Seller seller(Product product) {
        return sellerRepository.findById(product.seller().id());
    }
}
