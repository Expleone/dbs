package entities;

import jakarta.persistence.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "\"user\"")
@Inheritance(strategy = InheritanceType.JOINED)
@SecondaryTable(
        name = "real_name",
        pkJoinColumns = @PrimaryKeyJoinColumn(name = "login", referencedColumnName = "login")
)
public class User {
    @Id
    @Column(name = "login", nullable = false, length = 50)
    private String login;

    @ManyToMany
    @JoinTable(
            name = "inspect",
            joinColumns = @JoinColumn(name = "login"),
            inverseJoinColumns = @JoinColumn(name = "cbu_id")
    )
    private Set<CadastralBasicUnit> cadastralBasicUnits = new LinkedHashSet<>();

    @Column(name = "first_name", table = "real_name")
    private String firstName;

    @Column(name = "last_name", table = "real_name")
    private String lastName;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public Set<CadastralBasicUnit> getCadastralBasicUnits() {
        return cadastralBasicUnits;
    }

    public void setCadastralBasicUnits(Set<CadastralBasicUnit> cadastralBasicUnits) {
        this.cadastralBasicUnits = cadastralBasicUnits;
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

}