package entities;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "supervisor")
@PrimaryKeyJoinColumn(name = "login")
public class Supervisor extends User{
    @Column(name = "citizen_id", nullable = false, length = 20)
    private String citizenId;

    @Column(name = "access_level")
    private Integer accessLevel;

    @ManyToMany
    @JoinTable(
            name = "expanded_inspect",
            joinColumns = @JoinColumn(name = "login"),
            inverseJoinColumns = @JoinColumn(name = "cbu_id")
    )
    private Set<CadastralBasicUnit> expandedCadastralBasicUnits = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "manage",
            joinColumns = @JoinColumn(name = "login"),
            inverseJoinColumns = @JoinColumn(name = "proposal_number")
    )
    private Set<ProposalForEntry> proposalForEntries = new LinkedHashSet<>();

    @ElementCollection
    @CollectionTable(
            name = "supervisor_contact",
            joinColumns = @JoinColumn(name = "login")
    )
    @Column(name = "contact")
    private List<String> contacts;

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }

    public Integer getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(Integer accessLevel) {
        this.accessLevel = accessLevel;
    }

    public Set<CadastralBasicUnit> getExpandedCadastralBasicUnits() {
        return expandedCadastralBasicUnits;
    }

    public void setExpandedCadastralBasicUnits(Set<CadastralBasicUnit> cadastralBasicUnits) {
        this.expandedCadastralBasicUnits = cadastralBasicUnits;
    }

    public Set<ProposalForEntry> getProposalForEntries() {
        return proposalForEntries;
    }

    public void setProposalForEntries(Set<ProposalForEntry> proposalForEntries) {
        this.proposalForEntries = proposalForEntries;
    }

    public List<String> getContacts() {
        return contacts;
    }

    public void setContacts(List<String> contacts) {
        this.contacts = contacts;
    }

}