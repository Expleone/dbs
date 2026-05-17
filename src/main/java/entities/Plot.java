package entities;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "plot")
@PrimaryKeyJoinColumn(name = "cbu_id") // 1. Link to the parent table's primary key
public class Plot extends CadastralBasicUnit {
    @Column(name = "plot_number", nullable = false, length = 20)
    private String plotNumber;

    @Column(name = "cadastral_district", nullable = false, length = 100)
    private String cadastralDistrict;

    @Column(name = "land_type", length = 50)
    private String landType;

    @Column(name = "area_size", precision = 10, scale = 2)
    private BigDecimal areaSize;

    @Column(name = "municipality", length = 100)
    private String municipality;

    @Column(name = "plot_type", length = 50)
    private String plotType;

    @OneToMany(mappedBy = "plot")
    private Set<Building> buildings = new LinkedHashSet<>();

    public String getPlotNumber() {
        return plotNumber;
    }

    public void setPlotNumber(String plotNumber) {
        this.plotNumber = plotNumber;
    }

    public String getCadastralDistrict() {
        return cadastralDistrict;
    }

    public void setCadastralDistrict(String cadastralDistrict) {
        this.cadastralDistrict = cadastralDistrict;
    }

    public String getLandType() {
        return landType;
    }

    public void setLandType(String landType) {
        this.landType = landType;
    }

    public BigDecimal getAreaSize() {
        return areaSize;
    }

    public void setAreaSize(BigDecimal areaSize) {
        this.areaSize = areaSize;
    }

    public String getMunicipality() {
        return municipality;
    }

    public void setMunicipality(String municipality) {
        this.municipality = municipality;
    }

    public String getPlotType() {
        return plotType;
    }

    public void setPlotType(String plotType) {
        this.plotType = plotType;
    }

    public Set<Building> getBuildings() {
        return buildings;
    }

    public void setBuildings(Set<Building> buildings) {
        this.buildings = buildings;
    }

}