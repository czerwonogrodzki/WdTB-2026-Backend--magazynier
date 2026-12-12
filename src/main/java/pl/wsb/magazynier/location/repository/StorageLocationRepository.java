package pl.wsb.magazynier.location.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.magazynier.location.entity.StorageLocation;

import java.time.LocalDate;
import java.util.List;

public interface StorageLocationRepository extends JpaRepository<StorageLocation, Long> {

    // P2
    @Query("select distinct l from Document d join d.sourceLocation l where d.issueDate between :from and :to")
    List<StorageLocation> findSourceLocationsBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);
}