package cl.duoc.f1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.duoc.f1.dto.PeliculaRequestDTO;
import cl.duoc.f1.dto.PeliculaResponseDTO;
import cl.duoc.f1.entity.PeliculaEntity;
import cl.duoc.f1.repository.PeliculaRepository;

@Service

public class PeliculaService {

	private final PeliculaRepository peliculaRepository;

	public PeliculaService(PeliculaRepository peliculaRepository) {

		this.peliculaRepository = peliculaRepository;
	}

	public List<PeliculaResponseDTO> obtenerTodos() {

		return peliculaRepository.findAll().stream().map(this::toDTO).toList();
	}

	public PeliculaResponseDTO obtenerPorId(int id) {

		Optional<PeliculaEntity> pelicula = peliculaRepository.findById(id);
		return pelicula.map(this::toDTO).orElse(null);
	}

	public PeliculaResponseDTO crearPelicula(PeliculaRequestDTO peliculaRequest) {

		PeliculaEntity pelicula = new PeliculaEntity();
		pelicula.setTitulo(peliculaRequest.getTitulo());
		pelicula.setAnio(peliculaRequest.getAnio());
		pelicula.setDirector(peliculaRequest.getDirector());
		pelicula.setGenero(peliculaRequest.getGenero());
		pelicula.setDescripcion(peliculaRequest.getDescripcion());

		PeliculaEntity peliculaGuardada = peliculaRepository.save(pelicula);
		return toDTO(peliculaGuardada);
	}

	public PeliculaResponseDTO actualizarPelicula(int id, PeliculaRequestDTO peliculaRequest) {

		Optional<PeliculaEntity> peliculaOptional = peliculaRepository.findById(id);

		if (peliculaOptional.isEmpty()) {

			return null;
		}

		PeliculaEntity pelicula = peliculaOptional.get();
		pelicula.setTitulo(peliculaRequest.getTitulo());
		pelicula.setAnio(peliculaRequest.getAnio());
		pelicula.setDirector(peliculaRequest.getDirector());
		pelicula.setGenero(peliculaRequest.getGenero());
		pelicula.setDescripcion(peliculaRequest.getDescripcion());

		PeliculaEntity peliculaActualizada = peliculaRepository.save(pelicula);
		return toDTO(peliculaActualizada);
	}

	public boolean eliminarPelicula(int id) {

		if (peliculaRepository.existsById(id)) {
			peliculaRepository.deleteById(id);
			return true;
		}

		return false;
	}

	private PeliculaResponseDTO toDTO(PeliculaEntity pelicula) {

		return new PeliculaResponseDTO(
				pelicula.getId(),
				pelicula.getTitulo(),
				pelicula.getAnio(),
				pelicula.getDirector(),
				pelicula.getGenero(),
				pelicula.getDescripcion());
	}
}
