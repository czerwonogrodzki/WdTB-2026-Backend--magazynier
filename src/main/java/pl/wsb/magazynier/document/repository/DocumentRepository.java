package pl.wsb.magazynier.document.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.magazynier.document.entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> {

}