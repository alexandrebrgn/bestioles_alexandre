package org.sebsy.bestioles.demo;

import org.sebsy.bestioles.model.Animal;
import org.sebsy.bestioles.model.Person;
import org.sebsy.bestioles.repository.AnimalRepository;
import org.sebsy.bestioles.repository.PersonRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
@Profile("pages")
class DemoPages implements ApplicationRunner {

	private final PersonRepository personRepository;
	private final AnimalRepository animalRepository;

	DemoPages(PersonRepository personRepository, AnimalRepository animalRepository) {
		this.personRepository = personRepository;
		this.animalRepository = animalRepository;
	}

	@Override
	public void run(ApplicationArguments args) {
		reperer("étape 1 · findByAgeLessThan(40, page 0, taille 2, tri prénom)");
		Page<Person> moinsDe40 = personRepository.findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by("firstname")));
		afficherPage(moinsDe40);

		reperer("étape 2 · findByAgeLessThan(60, page 0, taille 10)");
		Page<Person> moinsDe60 = personRepository.findByAgeLessThan(60, PageRequest.of(0, 10));
		afficherPage(moinsDe60);

		reperer("étape 3 · findAll(page 1, taille 2, tri nom)");
		Page<Animal> animaux = animalRepository.findAll(PageRequest.of(1, 2, Sort.by("name")));
		afficherPage(animaux);

		reperer("étape 4 · findBySpeciesCommonName(Chat, page 0, taille 2)");
		Slice<Animal> chats = animalRepository.findBySpeciesCommonName("Chat", PageRequest.of(0, 2));
		System.out.println("    contenu = " + chats.getContent() + ", hasNext = " + chats.hasNext());

		reperer("fin");
	}

	private static void reperer(String repere) {
		System.out.println(">>> " + repere);
	}

	private static void afficherPage(Page<?> page) {
		System.out.println("    contenu = " + page.getContent() + ", pages = " + page.getTotalPages()
				+ ", éléments = " + page.getTotalElements());
	}

}
