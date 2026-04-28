package cl.duoc.f1.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.f1.dto.PeliculaRequestDTO;
import cl.duoc.f1.dto.PeliculaResponseDTO;
import cl.duoc.f1.service.PeliculaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

	private final PeliculaService peliculaService;

	public PeliculaController(PeliculaService peliculaService) {

		this.peliculaService = peliculaService;
	}

	// Obtener todas las peliculas
	@GetMapping
	public ResponseEntity<List<PeliculaResponseDTO>> obtenerTodos() {

		List<PeliculaResponseDTO> peliculas = peliculaService.obtenerTodos();
		peliculas.forEach(this::agregarLinks);
		return ResponseEntity.ok(peliculas);
	}

	// Obtener pelicula por ID
	@GetMapping("/{id}")
	public ResponseEntity<?> obtenerPorId(@PathVariable int id) {

		PeliculaResponseDTO pelicula = peliculaService.obtenerPorId(id);

		if (pelicula == null) {

			return ResponseEntity.notFound().build();
		}

		agregarLinks(pelicula);
		return ResponseEntity.ok(pelicula);
	}

	// Crear una nueva pelicula
	@PostMapping
	public ResponseEntity<PeliculaResponseDTO> crearPelicula(@Valid @RequestBody PeliculaRequestDTO peliculaRequest) {

		PeliculaResponseDTO peliculaCreada = peliculaService.crearPelicula(peliculaRequest);
		agregarLinks(peliculaCreada);
		return ResponseEntity.status(HttpStatus.CREATED).body(peliculaCreada);
	}

	// Actualizar una pelicula existente
	@PutMapping("/{id}")
	public ResponseEntity<?> actualizarPelicula(@PathVariable int id,
			@Valid @RequestBody PeliculaRequestDTO peliculaRequest) {

		PeliculaResponseDTO peliculaActualizada = peliculaService.actualizarPelicula(id, peliculaRequest);

		if (peliculaActualizada == null) {

			return ResponseEntity.notFound().build();
		}

		agregarLinks(peliculaActualizada);
		return ResponseEntity.ok(peliculaActualizada);
	}

	// Eliminar una pelicula
	@DeleteMapping("/{id}")
	public ResponseEntity<?> eliminarPelicula(@PathVariable int id) {

		boolean eliminado = peliculaService.eliminarPelicula(id);

		if (!eliminado) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.noContent().build();
	}

	// Metodo privado para agregar links HATEOAS
	private void agregarLinks(PeliculaResponseDTO pelicula) {
		pelicula.add(linkTo(methodOn(PeliculaController.class).obtenerPorId(pelicula.getId())).withSelfRel());
		pelicula.add(linkTo(methodOn(PeliculaController.class).obtenerTodos()).withRel("peliculas"));
		pelicula.add(linkTo(methodOn(PeliculaController.class).actualizarPelicula(pelicula.getId(), null))
				.withRel("actualizar"));
		pelicula.add(linkTo(methodOn(PeliculaController.class).eliminarPelicula(pelicula.getId()))
				.withRel("eliminar"));
	}
}
