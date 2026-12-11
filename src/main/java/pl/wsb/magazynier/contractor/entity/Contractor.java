package pl.wsb.magazynier.contractor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "contractors")
public class Contractor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "tax_id", unique = true, length = 20)
    private String taxId;

    @Enumerated(EnumType.STRING)
    @Column(name = "contractor_type", nullable = false, length = 20)
    private ContractorType contractorType;

    @Embedded
    private Address address;

    protected Contractor() {
    }

    public Contractor(String code, String name, String taxId, ContractorType contractorType, Address address) {
        this.code = code;
        this.name = name;
        this.taxId = taxId;
        this.contractorType = contractorType;
        this.address = address;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getTaxId() { return taxId; }
    public ContractorType getContractorType() { return contractorType; }
    public Address getAddress() { return address; }
}
