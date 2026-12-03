package org.sebsy.bestioles.model;

import static jakarta.persistence.GenerationType.IDENTITY;

import jakarta.persistence.*;

@Entity
public class Role {

    @Id @GeneratedValue(strategy = IDENTITY) private Integer id;
    @Column(unique = true) private String label;

    protected Role() {
    }

    @Override
    public String toString() {
        return "Role{id=" + id + ", label='" + label + "'}";
    }
}
