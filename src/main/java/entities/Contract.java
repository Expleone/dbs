package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "contract")

@SecondaryTable(
        name = "contract_expiration_date",
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "contract_number")
)
public class Contract {
    @Id
    @Column(name = "contract_number", nullable = false, length = 50)
    private String contractNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "primary_contract_number")
    private Contract primaryContractNumber;

    @Column(name = "type", nullable = false, length = 50)
    private String type;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "execution_date")
    private LocalDate executionDate;

    @Column(name = "effective_date")
    private LocalDate effectiveDate;

    @Column(name = "financial_legal_details", length = Integer.MAX_VALUE)
    private String financialLegalDetails;

    @OneToMany(mappedBy = "primaryContractNumber")
    private Set<Contract> contracts = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "contract_applies_to",
            joinColumns = @JoinColumn(name = "contract_number"),
            inverseJoinColumns = @JoinColumn(name = "cbu_id")
    )
    private Set<CadastralBasicUnit> cadastralBasicUnits = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "obligation",
            joinColumns = @JoinColumn(name = "contract_number"),
            inverseJoinColumns = @JoinColumn(name = "party_id")
    )
    private Set<Party> parties = new LinkedHashSet<>();

    @Column(name = "expiration_date", table = "contract_expiration_date")
    private LocalDate expirationDate;

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public Contract getPrimaryContractNumber() {
        return primaryContractNumber;
    }

    public void setPrimaryContractNumber(Contract primaryContractNumber) {
        this.primaryContractNumber = primaryContractNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getExecutionDate() {
        return executionDate;
    }

    public void setExecutionDate(LocalDate executionDate) {
        this.executionDate = executionDate;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    public String getFinancialLegalDetails() {
        return financialLegalDetails;
    }

    public void setFinancialLegalDetails(String financialLegalDetails) {
        this.financialLegalDetails = financialLegalDetails;
    }

    public Set<Contract> getContracts() {
        return contracts;
    }

    public void setContracts(Set<Contract> contracts) {
        this.contracts = contracts;
    }

    public Set<CadastralBasicUnit> getCadastralBasicUnits() {
        return cadastralBasicUnits;
    }

    public void setCadastralBasicUnits(Set<CadastralBasicUnit> cadastralBasicUnits) {
        this.cadastralBasicUnits = cadastralBasicUnits;
    }

    public Set<Party> getParties() {
        return parties;
    }

    public void setParties(Set<Party> parties) {
        this.parties = parties;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

}