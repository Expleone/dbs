package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "guest")
@PrimaryKeyJoinColumn(name = "login")
@SecondaryTable(name = "ip_address", pkJoinColumns = @PrimaryKeyJoinColumn(name = "login"))
public class Guest extends User {
    @Column(name = "ip_address", table = "ip_address")

    private String ipAddress;

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
}