package project.bai2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.bai2.entity.Product;
import project.bai2.respository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product product) {

        Product oldProduct = productRepository.findById(id)
                .orElseThrow();

        oldProduct.setName(product.getName());
        oldProduct.setDescription(product.getDescription());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setSize(product.getSize());
        oldProduct.setToppings(product.getToppings());

        return productRepository.save(oldProduct);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}
