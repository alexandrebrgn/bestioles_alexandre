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

    public Animal(String name, Sex sex, String color, Species species) {
        this.name = name;
        this.sex = sex;
        this.color = color;
        this.species = species;
    }

    public void modifier(String name, Sex sex, String color, Species species) {
        this.name = name;
        this.sex = sex;
        this.color = color;
        this.species = species;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Sex getSex() { return sex; }
    public String getColor() { return color; }
    public Species getSpecies() { return species; }

    @Override
    public String toString() {
        return "Animal[" + id + ", " + name + "]";
    }
}
