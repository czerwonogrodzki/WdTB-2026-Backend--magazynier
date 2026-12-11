package pl.wsb.magazynier.product.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 50)
    private String sku;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false, length = 10)
    private Unit unit;

    @Column(name = "min_stock_level")
    private Long minStockLevel;

    @Column(name = "ean", length = 13)
    private String ean;

    protected Product() { }

    public Product(String sku, String name, Unit unit, Long minStockLevel, String ean) {
        this.sku = sku;
        this.name = name;
        this.unit = unit;
        this.minStockLevel = minStockLevel;
        this.ean = ean;
    }

    public Long getId() { return id; }
    public String getSku() { return sku; }
    public String getName() { return name; }
    public Unit getUnit() { return unit; }
    public Long getMinStockLevel() { return minStockLevel; }
    public String getEan() { return ean; }
}