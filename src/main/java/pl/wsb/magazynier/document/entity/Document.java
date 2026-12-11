package pl.wsb.magazynier.document.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import pl.wsb.magazynier.account.domain.UserAccount;
import pl.wsb.magazynier.contractor.entity.Contractor;
import pl.wsb.magazynier.location.entity.StorageLocation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document_number", nullable = false, unique = true, length = 30)
    private String documentNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "document_definition_id", nullable = false)
    private DocumentDefinition definition;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private DocumentStatus status;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_location_id")
    private StorageLocation sourceLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_location_id")
    private StorageLocation targetLocation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contractor_id")
    private Contractor contractor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount createdBy;

    @OneToMany(mappedBy = "document")
    private List<DocumentLine> lines = new ArrayList<>();

    protected Document() {
    }

    public Document(String documentNumber, DocumentDefinition definition, DocumentStatus status, LocalDate issueDate, StorageLocation sourceLocation, StorageLocation targetLocation, Contractor contractor, UserAccount createdBy) {
        this.documentNumber = documentNumber;
        this.definition = definition;
        this.status = status;
        this.issueDate = issueDate;
        this.sourceLocation = sourceLocation;
        this.targetLocation = targetLocation;
        this.contractor = contractor;
        this.createdBy = createdBy;
    }

    public Long getId() { return id; }
    public String getDocumentNumber() { return documentNumber; }
    public DocumentDefinition getDefinition() { return definition; }
    public DocumentStatus getStatus() { return status; }
    public LocalDate getIssueDate() { return issueDate; }
    public StorageLocation getSourceLocation() { return sourceLocation; }
    public StorageLocation getTargetLocation() { return targetLocation; }
    public Contractor getContractor() { return contractor; }
    public UserAccount getCreatedBy() { return createdBy; }
    public List<DocumentLine> getLines() { return lines; }
}
