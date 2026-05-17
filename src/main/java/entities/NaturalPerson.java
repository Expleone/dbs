package entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "natural_person")
@PrimaryKeyJoinColumn(name = "party_id")
@SecondaryTable(
        name = "natural_person_tax_id",
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "personal_id", referencedColumnName = "personal_id")
)
public class NaturalPerson extends Party {
    @Column(name = "personal_id", nullable = false, length = 20)
    private String personalId;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "state", length = 50)
    private String state;

    @ManyToMany(mappedBy = "naturalPeople")
    private Set<LegalEntity> legalEntities = new LinkedHashSet<>();

    @Column(name = "tax_id", table = "natural_person_tax_id")
    private String taxId;

    public String getPersonalId() {
        return personalId;
    }

    public void setPersonalId(String personalId) {
        this.personalId = personalId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Set<LegalEntity> getLegalEntities() {
        return legalEntities;
    }

    public void setLegalEntities(Set<LegalEntity> legalEntities) {
        this.legalEntities = legalEntities;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

}