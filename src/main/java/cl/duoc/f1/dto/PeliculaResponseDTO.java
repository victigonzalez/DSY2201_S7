package cl.duoc.f1.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PeliculaResponseDTO extends RepresentationModel<PeliculaResponseDTO> {

	private int id;

	private String titulo;

	private int anio;

	private String director;

	private String genero;

	private String descripcion;
}
