package org.amanda.ee_demo_4;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/product")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductDto dto){

        return ResponseEntity.ok(service.createProduct(dto));
    }

    @GetMapping("/search")
    public ResponseEntity<Product> findByName(@Valid @RequestParam String name) {
        return ResponseEntity.ok(service.findByName(name));
    }

}
