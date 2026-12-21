package BuscadorLibro.model;

import jakarta.persistence.*;


@Entity //indica que es una entidad de base de datos
@Table(name="libros") //indica el nombre de la tabla de la bbdd
public class Libro {

	@Id //identifica la clave primaria
	@GeneratedValue(strategy=GenerationType.IDENTITY) //genera automaticamente el identificador
	private Long id;
	private String titulo;
	private String genero;
	private String autor;
	
	public Libro() {}

	public Long getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
	
	
}
