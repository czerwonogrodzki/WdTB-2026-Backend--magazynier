package pl.wsb.magazynier.location.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "storage_locations")
public class StorageLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Kod lokalizacji **/
    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "zone", length = 100)
    private String zone;

    @Enumerated(EnumType.STRING)
    @Column(name = "location_type", nullable = false, length = 20)
    private LocationType locationType;

    @Column(name = "max_weight_kg", precision = 10, scale = 2)
    private BigDecimal maxWeightKg;

    @Column(name = "active", nullable = false)
    private Boolean active;

    protected StorageLocation() {
    }

    public StorageLocation(String code, String zone, LocationType locationType, BigDecimal maxWeightKg, Boolean active) {
        this.code = code;
        this.zone = zone;
        this.locationType = locationType;
        this.maxWeightKg = maxWeightKg;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getZone() { return zone; }
    public LocationType getLocationType() { return locationType; }
    public BigDecimal getMaxWeightKg() { return maxWeightKg; }
    public Boolean getActive() { return active; }
}