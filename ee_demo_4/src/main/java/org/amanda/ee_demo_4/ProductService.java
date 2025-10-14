package org.amanda.ee_demo_4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ProductService {
    private final ProductRepository repo;

    @Autowired
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product createProduct(ProductDto dto) {

        Product product = new Product();

        product.setName(dto.name());
        product.setPrice(dto.price());

        return repo.save(product);
    }

    public Product findByName(String name) {
        return repo.findByName(name)
                .orElseThrow(() -> new ProductNotFoundException(name) );
    }
}
