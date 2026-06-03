package project.bai2.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.bai2.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
