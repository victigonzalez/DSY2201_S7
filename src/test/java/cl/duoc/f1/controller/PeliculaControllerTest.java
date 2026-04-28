package cl.duoc.f1.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import cl.duoc.f1.dto.PeliculaRequestDTO;
import cl.duoc.f1.dto.PeliculaResponseDTO;
import cl.duoc.f1.service.PeliculaService;

@WebMvcTest(PeliculaController.class)
@DisplayName("Pruebas Unitarias - PeliculaController")
class PeliculaControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private PeliculaService peliculaService;

	@Autowired
	private ObjectMapper objectMapper;

	private PeliculaResponseDTO peliculaResponseDTO;
	private PeliculaRequestDTO peliculaRequestDTO;

	@BeforeEach
	void setUp() {
		peliculaResponseDTO = new PeliculaResponseDTO();
		peliculaResponseDTO.setId(1);
		peliculaResponseDTO.setTitulo("Inception");
		peliculaResponseDTO.setAnio(2010);
		peliculaResponseDTO.setDirector("Christopher Nolan");
		peliculaResponseDTO.setGenero("Ciencia Ficcion");
		peliculaResponseDTO.setDescripcion("Un ladron que roba secretos corporativos.");

		peliculaRequestDTO = new PeliculaRequestDTO();
		peliculaRequestDTO.setTitulo("Inception");
		peliculaRequestDTO.setAnio(2010);
		peliculaRequestDTO.setDirector("Christopher Nolan");
		peliculaRequestDTO.setGenero("Ciencia Ficcion");
		peliculaRequestDTO.setDescripcion("Un ladron que roba secretos corporativos.");
	}

	@Test
	@DisplayName("GET /peliculas - Deberia obtener todas las peliculas")
	void deberiaObtenerTodasLasPeliculas() throws Exception {
		// Arrange
		PeliculaResponseDTO pelicula2 = new PeliculaResponseDTO();
		pelicula2.setId(2);
		pelicula2.setTitulo("The Matrix");
		pelicula2.setAnio(1999);
		pelicula2.setDirector("Wachowski");
		pelicula2.setGenero("Ciencia Ficcion");
		pelicula2.setDescripcion("Un hacker descubre la verdadera naturaleza de la realidad.");

		List<PeliculaResponseDTO> peliculas = Arrays.asList(peliculaResponseDTO, pelicula2);
		when(peliculaService.obtenerTodos()).thenReturn(peliculas);

		// Act & Assert
		mockMvc.perform(get("/peliculas").contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].id", is(1)))
				.andExpect(jsonPath("$[0].titulo", is("Inception")))
				.andExpect(jsonPath("$[1].id", is(2)))
				.andExpect(jsonPath("$[1].titulo", is("The Matrix")));

		verify(peliculaService, times(1)).obtenerTodos();
	}

	@Test
	@DisplayName("GET /peliculas - Deberia retornar lista vacia cuando no hay peliculas")
	void deberiaRetornarListaVaciaCuandoNoHayPeliculas() throws Exception {
		// Arrange
		when(peliculaService.obtenerTodos()).thenReturn(Collections.emptyList());

		// Act & Assert
		mockMvc.perform(get("/peliculas").contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(0)));

		verify(peliculaService, times(1)).obtenerTodos();
	}

	@Test
	@DisplayName("GET /peliculas/{id} - Deberia obtener pelicula por ID")
	void deberiaObtenerPeliculaPorId() throws Exception {
		// Arrange
		when(peliculaService.obtenerPorId(1)).thenReturn(peliculaResponseDTO);

		// Act & Assert
		mockMvc.perform(get("/peliculas/{id}", 1).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id", is(1)))
				.andExpect(jsonPath("$.titulo", is("Inception")))
				.andExpect(jsonPath("$.anio", is(2010)))
				.andExpect(jsonPath("$.director", is("Christopher Nolan")))
				.andExpect(jsonPath("$.genero", is("Ciencia Ficcion")));

		verify(peliculaService, times(1)).obtenerPorId(1);
	}

	@Test
	@DisplayName("GET /peliculas/{id} - Deberia retornar 404 cuando pelicula no existe")
	void deberiaRetornar404CuandoPeliculaNoExiste() throws Exception {
		// Arrange
		when(peliculaService.obtenerPorId(anyInt())).thenReturn(null);

		// Act & Assert
		mockMvc.perform(get("/peliculas/{id}", 99).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNotFound());

		verify(peliculaService, times(1)).obtenerPorId(99);
	}

	@Test
	@DisplayName("POST /peliculas - Deberia crear una nueva pelicula")
	void deberiaCrearNuevaPelicula() throws Exception {
		// Arrange
		when(peliculaService.crearPelicula(any(PeliculaRequestDTO.class))).thenReturn(peliculaResponseDTO);

		// Act & Assert
		mockMvc.perform(post("/peliculas").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(peliculaRequestDTO)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id", is(1)))
				.andExpect(jsonPath("$.titulo", is("Inception")))
				.andExpect(jsonPath("$.director", is("Christopher Nolan")));

		verify(peliculaService, times(1)).crearPelicula(any(PeliculaRequestDTO.class));
	}

	@Test
	@DisplayName("POST /peliculas - Deberia retornar 400 cuando datos son invalidos")
	void deberiaRetornar400CuandoDatosSonInvalidos() throws Exception {
		// Arrange
		PeliculaRequestDTO invalidDTO = new PeliculaRequestDTO();
		invalidDTO.setTitulo(""); // Titulo vacio
		invalidDTO.setAnio(1800); // Anio menor a 1888
		invalidDTO.setDirector(""); // Director vacio
		invalidDTO.setGenero(""); // Genero vacio

		// Act & Assert
		mockMvc.perform(post("/peliculas").contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(invalidDTO)))
				.andExpect(status().isBadRequest());
	}

	@Test
	@DisplayName("PUT /peliculas/{id} - Deberia actualizar una pelicula existente")
	void deberiaActualizarPeliculaExistente() throws Exception {
		// Arrange
		PeliculaResponseDTO peliculaActualizada = new PeliculaResponseDTO();
		peliculaActualizada.setId(1);
		peliculaActualizada.setTitulo("Inception - Director's Cut");
		peliculaActualizada.setAnio(2010);
		peliculaActualizada.setDirector("Christopher Nolan");
		peliculaActualizada.setGenero("Ciencia Ficcion");
		peliculaActualizada.setDescripcion("Version extendida.");

		when(peliculaService.actualizarPelicula(eq(1), any(PeliculaRequestDTO.class)))
				.thenReturn(peliculaActualizada);

		// Act & Assert
		mockMvc.perform(put("/peliculas/{id}", 1).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(peliculaRequestDTO)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id", is(1)))
				.andExpect(jsonPath("$.titulo", is("Inception - Director's Cut")));

		verify(peliculaService, times(1)).actualizarPelicula(eq(1), any(PeliculaRequestDTO.class));
	}

	@Test
	@DisplayName("PUT /peliculas/{id} - Deberia retornar 404 cuando pelicula no existe")
	void deberiaRetornar404AlActualizarPeliculaInexistente() throws Exception {
		// Arrange
		when(peliculaService.actualizarPelicula(anyInt(), any(PeliculaRequestDTO.class))).thenReturn(null);

		// Act & Assert
		mockMvc.perform(put("/peliculas/{id}", 99).contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(peliculaRequestDTO)))
				.andExpect(status().isNotFound());

		verify(peliculaService, times(1)).actualizarPelicula(eq(99), any(PeliculaRequestDTO.class));
	}

	@Test
	@DisplayName("DELETE /peliculas/{id} - Deberia eliminar una pelicula existente")
	void deberiaEliminarPeliculaExistente() throws Exception {
		// Arrange
		when(peliculaService.eliminarPelicula(1)).thenReturn(true);

		// Act & Assert
		mockMvc.perform(delete("/peliculas/{id}", 1).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNoContent());

		verify(peliculaService, times(1)).eliminarPelicula(1);
	}

	@Test
	@DisplayName("DELETE /peliculas/{id} - Deberia retornar 404 cuando pelicula no existe")
	void deberiaRetornar404AlEliminarPeliculaInexistente() throws Exception {
		// Arrange
		when(peliculaService.eliminarPelicula(anyInt())).thenReturn(false);

		// Act & Assert
		mockMvc.perform(delete("/peliculas/{id}", 99).contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isNotFound());

		verify(peliculaService, times(1)).eliminarPelicula(99);
	}
}
