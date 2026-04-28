package cl.duoc.f1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaRequestDTO {

	@NotBlank(message = "El título no puede estar vacío")
	@Size(min = 1, max = 200, message = "El título debe tener entre 1 y 200 caracteres")
	private String titulo;

	@Min(value = 1888, message = "El año no puede ser menor a 1888")
	private int anio;

	@NotBlank(message = "El director no puede estar vacío")
	@Size(min = 1, max = 100, message = "El director debe tener entre 1 y 100 caracteres")
	private String director;

	@NotBlank(message = "El género no puede estar vacío")
	@Size(min = 1, max = 50, message = "El género debe tener entre 1 y 50 caracteres")
	private String genero;

	@Size(max = 500, message = "La descripción no puede exceder los 500 caracteres")
	private String descripcion;
}
