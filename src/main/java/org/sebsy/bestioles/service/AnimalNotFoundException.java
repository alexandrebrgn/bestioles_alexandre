package org.sebsy.bestioles.service;

public class AnimalNotFoundException extends RuntimeException {

	public AnimalNotFoundException(Integer id) {
		super("Aucun animal d'identifiant " + id);
	}

}
