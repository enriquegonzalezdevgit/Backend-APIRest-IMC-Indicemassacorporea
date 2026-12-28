package com.run2biz.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.run2biz.api.model.Persona;
import com.run2biz.api.repository.PersonaRepository;

@Service
public class PersonaService {

	private final PersonaRepository personaRepository;

	public PersonaService(PersonaRepository personaRepository) {
		this.personaRepository = personaRepository;
	}

	public Persona create(Persona persona) {
		persona.setId(null);
		return personaRepository.save(persona);
	}

	public List<Persona> getAllPersonas() {
		return personaRepository.findAll();
	}

	public Optional<Persona> findById(Long id) {
		return personaRepository.findById(id);
	}

	public Optional<Persona> update(Long id, Persona datos) {
		return personaRepository.findById(id).map(persona -> {
			datos.setId(id);
			return personaRepository.save(datos);
		});
	}

	public boolean delete(Long id) {
		if (!personaRepository.existsById(id)) {
			return false;
		}
		personaRepository.deleteById(id);
		return true;
	}
}
