package com.run2biz.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiImcApplicationTests {

	@Autowired
	private MockMvc mvc;

	private static String persona(String nombre, double peso) {
		return String.format(java.util.Locale.ROOT, "{\"nombre\":\"%s\",\"edad\":30,\"peso\":%.1f,\"altura\":170}", nombre, peso);
	}

	@Test
	void creaConsultaActualizaYElimina() throws Exception {
		String url = mvc.perform(post("/api/persona/").header("Origin", "http://localhost:4200")
				.contentType(MediaType.APPLICATION_JSON).content(persona("Ana", 60)))
				.andExpect(status().isCreated())
				.andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:4200"))
				.andReturn().getResponse().getHeader("Location");

		mvc.perform(get(url)).andExpect(status().isOk()).andExpect(jsonPath("$.nombre").value("Ana"));
		mvc.perform(get("/api/persona/")).andExpect(jsonPath("$.length()").value(1));
		mvc.perform(put(url).contentType(MediaType.APPLICATION_JSON).content(persona("Ana", 65.5)))
				.andExpect(jsonPath("$.peso").value(65.5));
		mvc.perform(delete(url)).andExpect(status().isNoContent());
		mvc.perform(delete(url)).andExpect(status().isNotFound());
		mvc.perform(get(url)).andExpect(status().isNotFound());
	}

	@Test
	void rechazaDatosInvalidos() throws Exception {
		mvc.perform(post("/api/persona/").contentType(MediaType.APPLICATION_JSON).content(persona("", 60)))
				.andExpect(status().isBadRequest());
	}
}
