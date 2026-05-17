package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "building")
@PrimaryKeyJoinColumn(name = "cbu_id")
public class Building extends CadastralBasicUnit {
    @Column(name = "building_number", nullable = false, length = 20)
    private String buildingNumber;

    @Column(name = "municipality", nullable = false, length = 100)
    private String municipality;

    @Column(name = "municipality_part", nullable = false, length = 100)
    private String municipalityPart;

    @Column(name = "street_name", length = 100)
    private String streetName;

    @Column(name = "street_number", length = 20)
    private String streetNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumns({
            @JoinColumn(name = "plot_number", referencedColumnName = "plot_number"),
            @JoinColumn(name = "cadastral_district", referencedColumnName = "cadastral_district")
    })
    private Plot plot;

    @OneToOne(mappedBy = "building")
    private ConstructionObject constructionObject;

    @OneToMany(mappedBy = "building")
    private Set<Unit> units = new LinkedHashSet<>();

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

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getStreetNumber() {
        return streetNumber;
    }

    public void setStreetNumber(String streetNumber) {
        this.streetNumber = streetNumber;
    }

    public Plot getPlot() {
        return plot;
    }

    public void setPlot(Plot plot) {
        this.plot = plot;
    }

    public ConstructionObject getConstructionObject() {
        return constructionObject;
    }

    public void setConstructionObject(ConstructionObject constructionObject) {
        this.constructionObject = constructionObject;
    }

    public Set<Unit> getUnits() {
        return units;
    }

    public void setUnits(Set<Unit> units) {
        this.units = units;
    }

}