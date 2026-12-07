package org.sebsy.bestioles.repository;

import java.util.Collection;
import java.util.List;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

@RepositoryRestResource(path = "animaux", collectionResourceRel = "animaux", itemResourceRel = "animal")
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    List<Animal> findBySpecies(Species species);

    @RestResource(exported = false)
    List<Animal> findBySpeciesCommonName(String commonName);

    Slice<Animal> findBySpeciesCommonName(String commonName, Pageable pageable);

    List<Animal> findByColorIn(Collection<String> colors);

    long countBySex(Sex sex);

    @Query(value = "select * from animal where name like concat(:prefix, '%')", nativeQuery = true)
    List<Animal> findByNamePrefixNative(String prefix);
}
