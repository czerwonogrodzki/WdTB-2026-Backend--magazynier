package pl.wsb.magazynier.document.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.magazynier.document.entity.DocumentLine;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1DocumentLineRepositoryTest {

    @Autowired
    DocumentLineRepository repository;

    @Test
    @DisplayName("P1 Ruchy towaru o podanym SKU, od najnowszego")
    void movementsOfProductNewestFirst() {
        List<DocumentLine> found = repository.findByProduct_SkuOrderByDocument_IssueDateDesc("00001");

        assertThat(found)
                .extracting(dl -> dl.getDocument().getDocumentNumber())
                .containsExactly("PZR/2026/001", "WZ/2026/001", "MM/2026/001", "PZ/2026/001");
    }
}
