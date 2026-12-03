package org.sebsy.bestioles.model;

import static jakarta.persistence.GenerationType.IDENTITY;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

@Entity
public class Person {

    @Id @GeneratedValue(strategy = IDENTITY) private Integer id;
    private String firstname, lastname;
    private Integer age;
    @Column(unique = true) private String login;
    private String mdp;
    private boolean active = true;

    @ManyToMany
    private Set<Animal> animals = new HashSet<>();

    protected Person() {
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", firstname='" + firstname + "', lastname='" + lastname + "'}";
    }
}
