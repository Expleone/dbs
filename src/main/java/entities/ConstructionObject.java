package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "construction_object")
public class ConstructionObject {
    @EmbeddedId
    private ConstructionObjectId id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
            @JoinColumn(name = "building_number", referencedColumnName = "building_number", insertable = false, updatable = false),
            @JoinColumn(name = "municipality", referencedColumnName = "municipality", insertable = false, updatable = false),
            @JoinColumn(name = "municipality_part", referencedColumnName = "municipality_part", insertable = false, updatable = false)
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Building building;

    @Column(name = "municipality_district", length = 100)
    private String municipalityDistrict;

    @Column(name = "land_use", length = 100)
    private String landUse;

    @Column(name = "technical_economical_attributes", length = Integer.MAX_VALUE)
    private String technicalEconomicalAttributes;

    public ConstructionObjectId getId() {
        return id;
    }

    public void setId(ConstructionObjectId id) {
        this.id = id;
    }

    public Building getBuilding() {
        return building;
    }

    public void setBuilding(Building building) {
        this.building = building;
    }

    public String getMunicipalityDistrict() {
        return municipalityDistrict;
    }

    public void setMunicipalityDistrict(String municipalityDistrict) {
        this.municipalityDistrict = municipalityDistrict;
    }

    public String getLandUse() {
        return landUse;
    }

    public void setLandUse(String landUse) {
        this.landUse = landUse;
    }

    public String getTechnicalEconomicalAttributes() {
        return technicalEconomicalAttributes;
    }

    public void setTechnicalEconomicalAttributes(String technicalEconomicalAttributes) {
        this.technicalEconomicalAttributes = technicalEconomicalAttributes;
    }

}