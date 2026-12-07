package org.sebsy.bestioles.model;
import static jakarta.persistence.GenerationType.IDENTITY;

import jakarta.persistence.*;

@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(length = 1)
    private Sex sex;

    private String color;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Species species;

    protected Animal() {
    }

    @Override
    public String toString() {
        return "Animal[" + id + ", " + name + "]";
    }
}
