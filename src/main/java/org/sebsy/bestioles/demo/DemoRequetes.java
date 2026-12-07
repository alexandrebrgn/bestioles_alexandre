package org.sebsy.bestioles.demo;

import java.util.List;
import java.util.Optional;

import org.sebsy.bestioles.model.Sex;
import org.sebsy.bestioles.model.Species;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.sebsy.bestioles.repository.RoleRepository;
import org.sebsy.bestioles.repository.SpeciesRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("requetes")
class DemoRequetes implements ApplicationRunner {

	private final SpeciesRepository speciesRepository;
	private final AnimalRepository animalRepository;
	private final PersonRepository personRepository;
	private final RoleRepository roleRepository;

	DemoRequetes(SpeciesRepository speciesRepository, AnimalRepository animalRepository,
			PersonRepository personRepository, RoleRepository roleRepository) {
		this.speciesRepository = speciesRepository;
		this.animalRepository = animalRepository;
		this.personRepository = personRepository;
		this.roleRepository = roleRepository;
	}

	@Override
	public void run(ApplicationArguments args) {
		// Étape 3 : requêtes dérivées
		Optional<Species> chat = speciesRepository.findFirstByCommonName("Chat");
		afficher("findFirstByCommonName(Chat)", chat);
		afficher("findByLatinNameContainingIgnoreCase(LUPUS)",
				speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS"));

		afficher("findByLastnameOrFirstname(Martin, Karim)",
				personRepository.findByLastnameOrFirstname("Martin", "Karim"));
		afficher("findByAgeGreaterThanEqual(30)", personRepository.findByAgeGreaterThanEqual(30));
		afficher("findByActiveTrue()", personRepository.findByActiveTrue());

		afficher("findBySpecies(Chat)", animalRepository.findBySpecies(chat.orElseThrow()));
		afficher("findBySpeciesCommonName(Lapin)", animalRepository.findBySpeciesCommonName("Lapin"));
		afficher("findByColorIn([Roux, Gris])", animalRepository.findByColorIn(List.of("Roux", "Gris")));
		afficher("countBySex(F)", animalRepository.countBySex(Sex.F));

		// Étape 5 : @Query JPQL
		afficher("findAllSortedByCommonName()", speciesRepository.findAllSortedByCommonName());
		afficher("findByCommonNamePattern(C%)", speciesRepository.findByCommonNamePattern("C%"));
		afficher("findByAgeBetweenSorted(25, 40)", personRepository.findByAgeBetweenSorted(25, 40));

		// Étape 6 : SQL natif
		afficher("findByNamePrefixNative(Ca)", animalRepository.findByNamePrefixNative("Ca"));
	}

	private static void afficher(String appel, Object resultat) {
		System.out.println(">>> " + appel + " = " + resultat);
	}

}
