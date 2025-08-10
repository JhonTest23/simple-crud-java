package com.apirest.apirest.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.apirest.Entities.Product;
import com.apirest.apirest.Repositories.IProductRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private IProductRepository IProductRepository;

    @GetMapping("path")
    public List<Product> getMethodName(@RequestParam String param) {
        return IProductRepository.findAll();
    }

    @GetMapping("/{id}")
    public Product getProductById(@RequestParam Long id) {
        return IProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));
    }

    @PostMapping("path")
    public Product postMethodName(@RequestBody Product entity) {
        return IProductRepository.save(entity);
    }

    @PutMapping("path/{id}")
    public Product putMethodName(@PathVariable Long id, @RequestBody Product entity) {
        Product product = IProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));
        product.setName(entity.getName());
        product.setPrice(entity.getPrice());

        return IProductRepository.save(product);
    }

    @DeleteMapping("/{id}")
    public String DeleteProduct(@PathVariable Long id) {
        Product product = IProductRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el producto con el ID: " + id));

                IProductRepository.delete(product);
                return "El producto con el ID " + id + " fue eliminado correctamente";

    }
}
