package BuscadorLibro.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import BuscadorLibro.model.Libro;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro,Long>{

	@Query("""
			SELECT t FROM Libro t WHERE LOWER(t.nombre) LIKE LOWER(CONCAT('%',:buscar,'%'))
			OR LOWER(t.categoria) LIKE LOWER(CONCAT('%',:buscar,'%'))
			OR LOWER(t.descripcion) LIKE LOWER(CONCAT('%',:buscar,'%'))
			""")
	List<Libro> buscarTecnologia(
			@Param("buscar") String buscar);
}
