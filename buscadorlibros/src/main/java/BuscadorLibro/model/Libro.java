package BuscadorLibro.model;

import jakarta.persistence.*;


@Entity //indica que es una entidad de base de datos
@Table(name="tecnologia") //indica el nombre de la tabla de la bbdd
public class Libro {

	@Id //identifica la clave primaria
	@GeneratedValue(strategy=GenerationType.IDENTITY) //genera automaticamente el identificador
	private Long id;
	private String nombre;
	private String categoria;
	private String descripcion;
	
	public Libro() {}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
