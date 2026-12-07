package org.sebsy.bestioles.model;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Person {

    @Id @GeneratedValue(strategy = IDENTITY) private Integer id;
    private String firstname, lastname;
    private Integer age;
    @Column(unique = true) private String login;
    @JsonIgnore private String mdp;
    private boolean active = true;

    @ManyToMany
    private Set<Animal> animals = new HashSet<>();

    protected Person() {
    }

    public Integer getId() { return id; }
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public Integer getAge() { return age; }
    public String getLogin() { return login; }
    public String getMdp() { return mdp; }
    public boolean isActive() { return active; }
    public Set<Animal> getAnimals() { return animals; }

    @Override
    public String toString() {
        return "Person{id=" + id + ", firstname='" + firstname + "', lastname='" + lastname + "'}";
    }
}
