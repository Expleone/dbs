package entities;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "party")
@Inheritance(strategy = InheritanceType.JOINED)
public class Party {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "party_id", nullable = false)
    private Integer id;

    @Column(name = "address")
    private String address;

    @ManyToMany(mappedBy = "appealingParties")
    private Set<ProposalForEntry> appealedProposals = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "parties")
    private Set<Contract> contracts = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "own",
            joinColumns = @JoinColumn(name = "party_id"),
            inverseJoinColumns = @JoinColumn(name = "cbu_id")
    )
    private Set<CadastralBasicUnit> cadastralBasicUnits = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "submittingParties")
    private Set<ProposalForEntry> submittedProposals = new LinkedHashSet<>();

    @ElementCollection
    @CollectionTable(
            name = "party_contact",
            joinColumns = @JoinColumn(name = "party_id")
    )
    @Column(name = "contact")
    private List<String> contacts;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Set<ProposalForEntry> getAppealedProposals() {
        return appealedProposals;
    }

    public void setAppealedProposals(Set<ProposalForEntry> appealedProposals) {
        this.appealedProposals = appealedProposals;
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

    public Set<ProposalForEntry> getSubmittedProposals() {
        return submittedProposals;
    }

    public void setSubmittedProposals(Set<ProposalForEntry> submittedProposals) {
        this.submittedProposals = submittedProposals;
    }

    public List<String> getContacts() {
        return contacts;
    }

    public void setContacts(List<String> contacts) {
        this.contacts = contacts;
    }
}