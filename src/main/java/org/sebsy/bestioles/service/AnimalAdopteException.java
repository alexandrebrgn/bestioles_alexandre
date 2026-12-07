package org.sebsy.bestioles.service;

public class AnimalAdopteException extends RuntimeException {

	public AnimalAdopteException(String nom) {
		super(nom + " a au moins un propriétaire : il ne peut pas être supprimé");
	}

}
