package pl.wsb.magazynier.product.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3ProductRepositoryTest {

    @Autowired
    ProductRepository repository;

    @Test
    @DisplayName("P3 Obrót każdym towarem: nazwa, liczba ruchów, łączna ilość, od największej ilości")
    void productTurnover() {
        List<ProductTurnover> result = repository.findProductTurnover();

        assertThat(result)
                .extracting(ProductTurnover::getProductName,
                        ProductTurnover::getMovements,
                        ProductTurnover::getTotalQuantity)
                .containsExactly(
                        tuple("Produkt 3", 2L, 345003L),
                        tuple("Produkt 2", 4L, 2532L),
                        tuple("Produkt 1", 4L, 78L));
    }
}