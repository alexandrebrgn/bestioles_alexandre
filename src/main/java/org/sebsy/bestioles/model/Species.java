package org.sebsy.bestioles.model;
import static jakarta.persistence.GenerationType.IDENTITY;

import jakarta.persistence.*;

@Entity
public class Species {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Integer id;

    @Column(name = "common_name",
            nullable = false, length = 50)
    private String commonName;
    // latinName : même forme@Enumerated(EnumType.STRING)

    protected Species() {
    }
}