package pl.wsb.magazynier.location.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.magazynier.location.entity.StorageLocation;

public interface StorageLocationRepository extends JpaRepository<StorageLocation, Long> {

}