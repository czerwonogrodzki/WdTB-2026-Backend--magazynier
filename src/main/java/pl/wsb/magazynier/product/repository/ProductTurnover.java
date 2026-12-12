package pl.wsb.magazynier.product.repository;

public interface ProductTurnover {
    String getProductName();
    Long getMovements();
    Long getTotalQuantity();
}