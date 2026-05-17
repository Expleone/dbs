package entities;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "legal_entity")
@PrimaryKeyJoinColumn(name = "party_id") // 1. Link to the Party table's primary key
public class LegalEntity extends Party {
    @Column(name = "tax_id", nullable = false, length = 20)
    private String taxId;

    @Column(name = "bin", nullable = false, length = 20)
    private String bin;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "legal_form", length = 50)
    private String legalForm;

    @ManyToMany
    @JoinTable(
            name = "statutory_body",
            joinColumns = @JoinColumn(name = "tax_id", referencedColumnName = "tax_id"),
            inverseJoinColumns = @JoinColumn(name = "personal_id", referencedColumnName = "personal_id")
    )
    private Set<NaturalPerson> naturalPeople = new LinkedHashSet<>();

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getBin() {
        return bin;
    }

    public void setBin(String bin) {
        this.bin = bin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLegalForm() {
        return legalForm;
    }

    public void setLegalForm(String legalForm) {
        this.legalForm = legalForm;
    }

    public Set<NaturalPerson> getNaturalPeople() {
        return naturalPeople;
    }

    public void setNaturalPeople(Set<NaturalPerson> naturalPeople) {
        this.naturalPeople = naturalPeople;
    }

}