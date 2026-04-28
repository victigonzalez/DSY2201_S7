package cl.duoc.f1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import cl.duoc.f1.dto.PeliculaRequestDTO;
import cl.duoc.f1.dto.PeliculaResponseDTO;
import cl.duoc.f1.entity.PeliculaEntity;
import cl.duoc.f1.repository.PeliculaRepository;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas Unitarias - PeliculaService")
class PeliculaServiceTest {

	@Mock
	private PeliculaRepository peliculaRepository;

	@InjectMocks
	private PeliculaService peliculaService;

	private PeliculaEntity peliculaEntity;
	private PeliculaRequestDTO peliculaRequestDTO;

	@BeforeEach
	void setUp() {
		peliculaEntity = new PeliculaEntity();
		peliculaEntity.setId(1);
		peliculaEntity.setTitulo("Inception");
		peliculaEntity.setAnio(2010);
		peliculaEntity.setDirector("Christopher Nolan");
		peliculaEntity.setGenero("Ciencia Ficcion");
		peliculaEntity.setDescripcion("Un ladron que roba secretos corporativos a traves del uso de la tecnologia de suenos.");

		peliculaRequestDTO = new PeliculaRequestDTO();
		peliculaRequestDTO.setTitulo("Inception");
		peliculaRequestDTO.setAnio(2010);
		peliculaRequestDTO.setDirector("Christopher Nolan");
		peliculaRequestDTO.setGenero("Ciencia Ficcion");
		peliculaRequestDTO.setDescripcion("Un ladron que roba secretos corporativos a traves del uso de la tecnologia de suenos.");
	}

	@Test
	@DisplayName("Deberia obtener todas las peliculas")
	void deberiaObtenerTodasLasPeliculas() {
		// Arrange
		PeliculaEntity pelicula2 = new PeliculaEntity();
		pelicula2.setId(2);
		pelicula2.setTitulo("The Matrix");
		pelicula2.setAnio(1999);
		pelicula2.setDirector("Wachowski");
		pelicula2.setGenero("Ciencia Ficcion");
		pelicula2.setDescripcion("Un hacker descubre la verdadera naturaleza de la realidad.");

		when(peliculaRepository.findAll()).thenReturn(Arrays.asList(peliculaEntity, pelicula2));

		// Act
		List<PeliculaResponseDTO> resultado = peliculaService.obtenerTodos();

		// Assert
		assertNotNull(resultado);
		assertEquals(2, resultado.size());
		assertEquals("Inception", resultado.get(0).getTitulo());
		assertEquals("The Matrix", resultado.get(1).getTitulo());
		verify(peliculaRepository, times(1)).findAll();
	}

	@Test
	@DisplayName("Deberia obtener pelicula por ID cuando existe")
	void deberiaObtenerPeliculaPorIdCuandoExiste() {
		// Arrange
		when(peliculaRepository.findById(1)).thenReturn(Optional.of(peliculaEntity));

		// Act
		PeliculaResponseDTO resultado = peliculaService.obtenerPorId(1);

		// Assert
		assertNotNull(resultado);
		assertEquals(1, resultado.getId());
		assertEquals("Inception", resultado.getTitulo());
		assertEquals(2010, resultado.getAnio());
		assertEquals("Christopher Nolan", resultado.getDirector());
		assertEquals("Ciencia Ficcion", resultado.getGenero());
		verify(peliculaRepository, times(1)).findById(1);
	}

	@Test
	@DisplayName("Deberia retornar null cuando pelicula no existe")
	void deberiaRetornarNullCuandoPeliculaNoExiste() {
		// Arrange
		when(peliculaRepository.findById(anyInt())).thenReturn(Optional.empty());

		// Act
		PeliculaResponseDTO resultado = peliculaService.obtenerPorId(99);

		// Assert
		assertNull(resultado);
		verify(peliculaRepository, times(1)).findById(99);
	}

	@Test
	@DisplayName("Deberia crear una nueva pelicula")
	void deberiaCrearNuevaPelicula() {
		// Arrange
		when(peliculaRepository.save(any(PeliculaEntity.class))).thenReturn(peliculaEntity);

		// Act
		PeliculaResponseDTO resultado = peliculaService.crearPelicula(peliculaRequestDTO);

		// Assert
		assertNotNull(resultado);
		assertEquals("Inception", resultado.getTitulo());
		assertEquals(2010, resultado.getAnio());
		assertEquals("Christopher Nolan", resultado.getDirector());
		assertEquals("Ciencia Ficcion", resultado.getGenero());
		verify(peliculaRepository, times(1)).save(any(PeliculaEntity.class));
	}

	@Test
	@DisplayName("Deberia actualizar una pelicula existente")
	void deberiaActualizarPeliculaExistente() {
		// Arrange
		PeliculaRequestDTO updateDTO = new PeliculaRequestDTO();
		updateDTO.setTitulo("Inception - Director's Cut");
		updateDTO.setAnio(2010);
		updateDTO.setDirector("Christopher Nolan");
		updateDTO.setGenero("Ciencia Ficcion");
		updateDTO.setDescripcion("Version extendida del director.");

		PeliculaEntity peliculaActualizada = new PeliculaEntity();
		peliculaActualizada.setId(1);
		peliculaActualizada.setTitulo("Inception - Director's Cut");
		peliculaActualizada.setAnio(2010);
		peliculaActualizada.setDirector("Christopher Nolan");
		peliculaActualizada.setGenero("Ciencia Ficcion");
		peliculaActualizada.setDescripcion("Version extendida del director.");

		when(peliculaRepository.findById(1)).thenReturn(Optional.of(peliculaEntity));
		when(peliculaRepository.save(any(PeliculaEntity.class))).thenReturn(peliculaActualizada);

		// Act
		PeliculaResponseDTO resultado = peliculaService.actualizarPelicula(1, updateDTO);

		// Assert
		assertNotNull(resultado);
		assertEquals("Inception - Director's Cut", resultado.getTitulo());
		assertEquals("Version extendida del director.", resultado.getDescripcion());
		verify(peliculaRepository, times(1)).findById(1);
		verify(peliculaRepository, times(1)).save(any(PeliculaEntity.class));
	}

	@Test
	@DisplayName("Deberia retornar null al actualizar pelicula inexistente")
	void deberiaRetornarNullAlActualizarPeliculaInexistente() {
		// Arrange
		when(peliculaRepository.findById(anyInt())).thenReturn(Optional.empty());

		// Act
		PeliculaResponseDTO resultado = peliculaService.actualizarPelicula(99, peliculaRequestDTO);

		// Assert
		assertNull(resultado);
		verify(peliculaRepository, times(1)).findById(99);
		verify(peliculaRepository, times(0)).save(any(PeliculaEntity.class));
	}

	@Test
	@DisplayName("Deberia eliminar pelicula existente")
	void deberiaEliminarPeliculaExistente() {
		// Arrange
		when(peliculaRepository.existsById(1)).thenReturn(true);

		// Act
		boolean resultado = peliculaService.eliminarPelicula(1);

		// Assert
		assertTrue(resultado);
		verify(peliculaRepository, times(1)).existsById(1);
		verify(peliculaRepository, times(1)).deleteById(1);
	}

	@Test
	@DisplayName("Deberia retornar false al eliminar pelicula inexistente")
	void deberiaRetornarFalseAlEliminarPeliculaInexistente() {
		// Arrange
		when(peliculaRepository.existsById(anyInt())).thenReturn(false);

		// Act
		boolean resultado = peliculaService.eliminarPelicula(99);

		// Assert
		assertFalse(resultado);
		verify(peliculaRepository, times(1)).existsById(99);
		verify(peliculaRepository, times(0)).deleteById(anyInt());
	}
}
