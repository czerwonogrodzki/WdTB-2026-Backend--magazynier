package pl.wsb.magazynier.document.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import pl.wsb.magazynier.product.entity.Product;

@Entity
@Table(name = "document_lines", uniqueConstraints = @UniqueConstraint(columnNames = {"document_id", "line_no"}))
public class DocumentLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;

    @Column(name = "line_no", nullable = false)
    private Integer lineNo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "quantity", nullable = false)
    private Long quantity;

    protected DocumentLine() {
    }

    public DocumentLine(Document document, Integer lineNo, Product product, Long quantity) {
        this.document = document;
        this.lineNo = lineNo;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public Document getDocument() { return document; }
    public Integer getLineNo() { return lineNo; }
    public Product getProduct() { return product; }
    public Long getQuantity() { return quantity; }
}
