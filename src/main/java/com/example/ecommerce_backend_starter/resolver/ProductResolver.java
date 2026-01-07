package com.example.ecommerce_backend_starter.resolver;

import com.example.ecommerce_backend_starter.model.Product;
import com.example.ecommerce_backend_starter.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductResolver {

    @Autowired
    private ProductRepository productRepository;

    // Query mappings
    @QueryMapping
    public List<Product> allProducts() {
        return productRepository.findAll();
    }

    @QueryMapping
    public Optional<Product> productById(@Argument String id) {
        return productRepository.findById(id);
    }

    @QueryMapping
    public List<Product> productsByName(@Argument String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @QueryMapping
    public List<Product> productsByTag(@Argument String tag) {
        return productRepository.findByTagsContaining(tag);
    }

    // Mutation mappings
    @MutationMapping
    public Product createProduct(@Argument String name, @Argument double price,
            @Argument String alt, @Argument String image,
            @Argument List<String> tags) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setAlt(alt);
        product.setImage(image);
        product.setTags(tags);
        return productRepository.save(product);
    }

    @MutationMapping
    public Product updateProduct(@Argument String id, @Argument String name,
            @Argument Double price, @Argument String alt,
            @Argument String image, @Argument List<String> tags) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            Product product = optionalProduct.get();
            if (name != null)
                product.setName(name);
            if (price != null)
                product.setPrice(price);
            if (alt != null)
                product.setAlt(alt);
            if (image != null)
                product.setImage(image);
            if (tags != null)
                product.setTags(tags);
            return productRepository.save(product);
        } else {
            throw new RuntimeException("Product not found with id: " + id);
        }
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument String id) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        if (optionalProduct.isPresent()) {
            productRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}