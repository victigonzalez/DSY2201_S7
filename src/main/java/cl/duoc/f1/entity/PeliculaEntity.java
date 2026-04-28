package cl.duoc.f1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PELICULA")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class PeliculaEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pelicula_seq")
	@SequenceGenerator(name = "pelicula_seq", sequenceName = "PELICULA_SEQ", allocationSize = 1)
	@Column(name = "ID")
	private int id;

	@Column(name = "TITULO")
	private String titulo;

	@Column(name = "ANIO")
	private int anio;

	@Column(name = "DIRECTOR")
	private String director;

	@Column(name = "GENERO")
	private String genero;

	@Column(name = "DESCRIPCION")
	private String descripcion;
}
