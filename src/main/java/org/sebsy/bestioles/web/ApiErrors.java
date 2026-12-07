package org.sebsy.bestioles.web;

import java.net.URI;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

import org.sebsy.bestioles.service.AnimalAdopteException;
import org.sebsy.bestioles.service.AnimalNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
class ApiErrors extends ResponseEntityExceptionHandler {

	private static final String TYPES = "https://bestioles.sebsy.org/erreurs/";

	@ExceptionHandler(AnimalNotFoundException.class)
	ProblemDetail animalIntrouvable(AnimalNotFoundException e) {
		return probleme(HttpStatus.NOT_FOUND, "Animal introuvable", "animal-introuvable", e.getMessage());
	}

	@ExceptionHandler(AnimalAdopteException.class)
	ProblemDetail animalAdopte(AnimalAdopteException e) {
		return probleme(HttpStatus.CONFLICT, "Animal adopté", "animal-adopte", e.getMessage());
	}

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		Map<String, String> erreurs = new TreeMap<>();
		ex.getBindingResult().getFieldErrors().stream()
				.sorted(Comparator.comparing(FieldError::getDefaultMessage))
				.forEach(e -> erreurs.merge(e.getField(), e.getDefaultMessage(), (a, b) -> a + " ; " + b));
		ProblemDetail probleme = probleme(HttpStatus.BAD_REQUEST, "Données invalides", "donnees-invalides",
				"Le formulaire contient " + ex.getErrorCount() + " erreur(s).");
		probleme.setProperty("erreurs", erreurs);
		return handleExceptionInternal(ex, probleme, headers, status, request);
	}

	private static ProblemDetail probleme(HttpStatus status, String titre, String type, String detail) {
		ProblemDetail probleme = ProblemDetail.forStatusAndDetail(status, detail);
		probleme.setTitle(titre);
		probleme.setType(URI.create(TYPES + type));
		return probleme;
	}

}
