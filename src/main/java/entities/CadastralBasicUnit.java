package entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "cadastral_basic_unit")
@Inheritance(strategy = InheritanceType.JOINED)
public class CadastralBasicUnit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cbu_id", nullable = false)
    private Integer id;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Column(name = "administrative_note", length = Integer.MAX_VALUE)
    private String administrativeNote;

    @ManyToMany(mappedBy = "cadastralBasicUnits")
    private Set<Contract> contracts = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "expandedCadastralBasicUnits")
    private Set<Supervisor> supervisors = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "cadastralBasicUnits")
    private Set<User> users = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "cadastralBasicUnits")
    private Set<Party> parties = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "cadastralBasicUnits")
    private Set<ProposalForEntry> proposalForEntries = new LinkedHashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getAdministrativeNote() {
        return administrativeNote;
    }

    public void setAdministrativeNote(String administrativeNote) {
        this.administrativeNote = administrativeNote;
    }

    public Set<Contract> getContracts() {
        return contracts;
    }

    public void setContracts(Set<Contract> contracts) {
        this.contracts = contracts;
    }

    public Set<Supervisor> getSupervisors() {
        return supervisors;
    }

    public void setSupervisors(Set<Supervisor> supervisors) {
        this.supervisors = supervisors;
    }

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }

    public Set<Party> getParties() {
        return parties;
    }

    public void setParties(Set<Party> parties) {
        this.parties = parties;
    }

    public Set<ProposalForEntry> getProposalForEntries() {
        return proposalForEntries;
    }

    public void setProposalForEntries(Set<ProposalForEntry> proposalForEntries) {
        this.proposalForEntries = proposalForEntries;
    }

}