package com.run2biz.api.rest;

import java.net.URI;
import java.util.List;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.run2biz.api.model.Persona;
import com.run2biz.api.service.PersonaService;

@RestController
@RequestMapping("/api/persona")
@CrossOrigin(origins = "${app.cors.origin}")
public class PersonaREST {

	private final PersonaService personaService;

	public PersonaREST(PersonaService personaService) {
		this.personaService = personaService;
	}

	@PostMapping
	public ResponseEntity<Persona> guardar(@Valid @RequestBody Persona persona) {
		Persona nueva = personaService.create(persona);
		return ResponseEntity.created(URI.create("/api/persona/" + nueva.getId())).body(nueva);
	}

	@GetMapping
	public List<Persona> listarPersonas() {
		return personaService.getAllPersonas();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Persona> buscarPersona(@PathVariable Long id) {
		return ResponseEntity.of(personaService.findById(id));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Persona> actualizarPersona(@PathVariable Long id, @Valid @RequestBody Persona persona) {
		return ResponseEntity.of(personaService.update(id, persona));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable Long id) {
		return personaService.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}
}
