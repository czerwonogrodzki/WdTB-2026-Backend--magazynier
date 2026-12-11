package pl.wsb.magazynier.document.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "document_definitions")
public class DocumentDefinition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 10)
    private String code;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", nullable = false, length = 20)
    private MovementType movementType;

    @Column(name = "number_prefix", nullable = false, length = 10)
    private String numberPrefix;

    @Column(name = "requires_contractor", nullable = false)
    private Boolean requiresContractor;

    @Column(name = "active", nullable = false)
    private Boolean active;

    protected DocumentDefinition() {
    }

    public DocumentDefinition(String code, String name, MovementType movementType, String numberPrefix, Boolean requiresContractor, Boolean active) {
        this.code = code;
        this.name = name;
        this.movementType = movementType;
        this.numberPrefix = numberPrefix;
        this.requiresContractor = requiresContractor;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public MovementType getMovementType() { return movementType; }
    public String getNumberPrefix() { return numberPrefix; }
    public Boolean getRequiresContractor() { return requiresContractor; }
    public Boolean getActive() { return active; }
}