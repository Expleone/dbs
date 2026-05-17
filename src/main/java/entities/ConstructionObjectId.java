package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ConstructionObjectId implements Serializable {
    private static final long serialVersionUID = 4561464433030329836L;
    @Column(name = "building_number", nullable = false, length = 20)
    private String buildingNumber;

    @Column(name = "municipality", nullable = false, length = 100)
    private String municipality;

    @Column(name = "municipality_part", nullable = false, length = 100)
    private String municipalityPart;

    public String getBuildingNumber() {
        return buildingNumber;
    }

    public void setBuildingNumber(String buildingNumber) {
        this.buildingNumber = buildingNumber;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public String getMunicipalityPart() {
        return municipalityPart;
    }

    public void setMunicipalityPart(String municipalityPart) {
        this.municipalityPart = municipalityPart;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ConstructionObjectId entity = (ConstructionObjectId) o;
        return Objects.equals(this.buildingNumber, entity.buildingNumber) &&
                Objects.equals(this.municipality, entity.municipality) &&
                Objects.equals(this.municipalityPart, entity.municipalityPart);
    }

    @Override
    public int hashCode() {
        return Objects.hash(buildingNumber, municipality, municipalityPart);
    }
}