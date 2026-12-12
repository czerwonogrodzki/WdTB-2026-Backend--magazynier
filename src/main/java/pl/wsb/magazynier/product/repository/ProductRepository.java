package pl.wsb.magazynier.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.magazynier.product.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Query("select dl.product.name as productName, count(dl) as movements, sum(dl.quantity) as totalQuantity "
            + "from DocumentLine dl group by dl.product.name order by sum(dl.quantity) desc")
    List<ProductTurnover> findProductTurnover();
}