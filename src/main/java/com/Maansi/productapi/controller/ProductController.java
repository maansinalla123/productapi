package com.Maansi.productapi.controller;

import com.Maansi.productapi.model.Product;
import com.Maansi.productapi.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Product getOne(@PathVariable Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody Product product) {
        product.setId(null); // always create, never overwrite
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Integer id, @Valid @RequestBody Product product) {
        Product existing = getOne(id);
        existing.setName(product.getName());
        existing.setQty(product.getQty());
        existing.setPrice(product.getPrice());
        return repository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        repository.delete(getOne(id));
    }
    @PatchMapping("/{id}")
    public Product patch(@PathVariable Integer id, @RequestBody Product product) {
        Product existing = getOne(id);

        if (product.getName() != null) {
            if (product.getName().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name cannot be empty");
            }
            existing.setName(product.getName());
        }
        if (product.getQty() != null) {
            if (product.getQty() < 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity cannot be negative");
            }
            existing.setQty(product.getQty());
        }
        if (product.getPrice() != null) {
            if (product.getPrice().signum() < 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Price cannot be negative");
            }
            existing.setPrice(product.getPrice());
        }
        return repository.save(existing);
    }
}