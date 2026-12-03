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

    @Column(name = "couleur")
    private String color;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Species species;
}
