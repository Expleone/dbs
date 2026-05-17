package entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "proposal_for_entry")
public class ProposalForEntry {
    @Id
    @Column(name = "proposal_number", nullable = false, length = 50)
    private String proposalNumber;

    @Column(name = "submission_date", nullable = false)
    private LocalDate submissionDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "appeal_deadline")
    private LocalDate appealDeadline;

    @ManyToMany
    @JoinTable(
            name = "appeal",
            joinColumns = @JoinColumn(name = "proposal_number"),
            inverseJoinColumns = @JoinColumn(name = "party_id")
    )
    private Set<Party> appealingParties = new LinkedHashSet<>();

    @ManyToMany(mappedBy = "proposalForEntries")
    private Set<Supervisor> supervisors = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "proposal_applies_to",
            joinColumns = @JoinColumn(name = "proposal_number"),
            inverseJoinColumns = @JoinColumn(name = "cbu_id")
    )
    private Set<CadastralBasicUnit> cadastralBasicUnits = new LinkedHashSet<>();

    @ManyToMany
    @JoinTable(
            name = "submit",
            joinColumns = @JoinColumn(name = "proposal_number"),
            inverseJoinColumns = @JoinColumn(name = "party_id")
    )
    private Set<Party> submittingParties = new LinkedHashSet<>();

    public String getProposalNumber() {
        return proposalNumber;
    }

    public void setProposalNumber(String proposalNumber) {
        this.proposalNumber = proposalNumber;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getAppealDeadline() {
        return appealDeadline;
    }

    public void setAppealDeadline(LocalDate appealDeadline) {
        this.appealDeadline = appealDeadline;
    }

    public Set<Party> getAppealingParties() {
        return appealingParties;
    }

    public void setAppealingParties(Set<Party> appealingParties) {
        this.appealingParties = appealingParties;
    }

    public Set<Supervisor> getSupervisors() {
        return supervisors;
    }

    public void setSupervisors(Set<Supervisor> supervisors) {
        this.supervisors = supervisors;
    }

    public Set<CadastralBasicUnit> getCadastralBasicUnits() {
        return cadastralBasicUnits;
    }

    public void setCadastralBasicUnits(Set<CadastralBasicUnit> cadastralBasicUnits) {
        this.cadastralBasicUnits = cadastralBasicUnits;
    }

    public Set<Party> getSubmittingParties() {
        return submittingParties;
    }

    public void setSubmittingParties(Set<Party> submittingParties) {
        this.submittingParties = submittingParties;
    }

}