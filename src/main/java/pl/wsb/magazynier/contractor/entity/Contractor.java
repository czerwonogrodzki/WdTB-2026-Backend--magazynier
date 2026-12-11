package pl.wsb.magazynier.contractor.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import pl.wsb.magazynier.account.domain.UserAccount;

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

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id")
    private UserAccount account;

    protected Contractor() {
    }

    public Contractor(String code, String name, String taxId, ContractorType contractorType, Address address, UserAccount account) {
        this.code = code;
        this.name = name;
        this.taxId = taxId;
        this.contractorType = contractorType;
        this.address = address;
        this.account = account;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getTaxId() { return taxId; }
    public ContractorType getContractorType() { return contractorType; }
    public Address getAddress() { return address; }
    public UserAccount getAccount() { return account; }
}
