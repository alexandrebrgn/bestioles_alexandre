package org.sebsy.bestioles.service;

import java.util.List;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.SpeciesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AnimalService {

	private final AnimalRepository animals;
	private final SpeciesRepository species;

	public AnimalService(AnimalRepository animals, SpeciesRepository species) {
		this.animals = animals;
		this.species = species;
	}

	public Page<AnimalDto> lister(Pageable pageable) {
		return animals.findAll(pageable).map(AnimalDto::of);
	}

	public AnimalDto trouver(Integer id) {
		return AnimalDto.of(charger(id));
	}

	public List<EspeceDto> especes() {
		return species.findAllSortedByCommonName().stream().map(EspeceDto::of).toList();
	}

	@Transactional
	public AnimalDto creer(AnimalForm form) {
		Animal animal = new Animal(form.name(), form.sex(), form.color(), species.getReferenceById(form.especeId()));
		return AnimalDto.of(animals.save(animal));
	}

	@Transactional
	public AnimalDto modifier(Integer id, AnimalForm form) {
		Animal animal = charger(id);
		animal.modifier(form.name(), form.sex(), form.color(), species.getReferenceById(form.especeId()));
		return AnimalDto.of(animal);
	}

	@Transactional
	public void supprimer(Integer id) {
		Animal animal = charger(id);
		if (animals.aUnProprietaire(id)) {
			throw new AnimalAdopteException(animal.getName());
		}
		animals.delete(animal);
	}

	private Animal charger(Integer id) {
		return animals.findById(id).orElseThrow(() -> new AnimalNotFoundException(id));
	}

}
