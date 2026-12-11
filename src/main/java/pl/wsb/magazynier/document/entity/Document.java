package pl.wsb.magazynier.document.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document_number", nullable = false, unique = true, length = 30)
    private String documentNumber;

    @Column(name = "definition_code", nullable = false, length = 10)
    private String definitionCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private DocumentStatus status;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "product_sku", nullable = false, length = 50)
    private String productSku;

    @Column(name = "quantity", nullable = false)
    private Long quantity;

    @Column(name = "source_location_code", length = 30)
    private String sourceLocationCode;

    @Column(name = "target_location_code", length = 30)
    private String targetLocationCode;

    @Column(name = "contractor_code", length = 30)
    private String contractorCode;

    protected Document() {
    }

    public Document(String documentNumber, String definitionCode, DocumentStatus status, LocalDate issueDate, String productSku, Long quantity, String sourceLocationCode, String targetLocationCode, String contractorCode) {
        this.documentNumber = documentNumber;
        this.definitionCode = definitionCode;
        this.status = status;
        this.issueDate = issueDate;
        this.productSku = productSku;
        this.quantity = quantity;
        this.sourceLocationCode = sourceLocationCode;
        this.targetLocationCode = targetLocationCode;
        this.contractorCode = contractorCode;
    }

    public Long getId() {
        return id;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public String getDefinitionCode() {
        return definitionCode;
    }

    public DocumentStatus getStatus() {
        return status;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public String getProductSku() {
        return productSku;
    }

    public Long getQuantity() {
        return quantity;
    }

    public String getSourceLocationCode() {
        return sourceLocationCode;
    }

    public String getTargetLocationCode() {
        return targetLocationCode;
    }

    public String getContractorCode() {
        return contractorCode;
    }
}