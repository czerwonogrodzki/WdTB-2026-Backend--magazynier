package pl.wsb.magazynier.location.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.magazynier.location.entity.StorageLocation;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2StorageLocationRepositoryTest {

    @Autowired
    StorageLocationRepository repository;

    @Test
    @DisplayName("P2 Lokalizacje z których wydano towar w podanym okresie; każda raz")
    void sourceLocationsInPeriod() {
        List<StorageLocation> found = repository.findSourceLocationsBetween(
                LocalDate.of(2026, 10, 15), LocalDate.of(2026, 10, 31));

        // INW/2026/001 oraz WZ/2026/003 -> A-01-02;
        // WZ/2026/002 -> P-01-01
        assertThat(found).extracting(StorageLocation::getCode)
                .containsExactlyInAnyOrder("A-01-02", "P-01-01");
    }
}