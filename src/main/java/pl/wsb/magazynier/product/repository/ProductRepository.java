package pl.wsb.magazynier.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.magazynier.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}