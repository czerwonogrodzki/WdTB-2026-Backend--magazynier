package pl.wsb.magazynier.document.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.magazynier.document.entity.DocumentLine;

import java.util.List;

public interface DocumentLineRepository extends JpaRepository<DocumentLine, Long> {
    List<DocumentLine> findByProduct_Sku(String sku);

    List<DocumentLine> findByProduct_SkuOrderByDocument_IssueDateDesc(String sku);
}
