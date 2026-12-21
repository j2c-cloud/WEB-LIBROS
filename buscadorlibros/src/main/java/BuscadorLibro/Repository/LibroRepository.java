package BuscadorLibro.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import BuscadorLibro.model.Libro;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro,Long>{

	@Query("""
			SELECT t FROM Libro t WHERE LOWER(t.titulo) LIKE LOWER(CONCAT('%',:buscar,'%'))
			OR LOWER(t.genero) LIKE LOWER(CONCAT('%',:buscar,'%'))
			OR LOWER(t.autor) LIKE LOWER(CONCAT('%',:buscar,'%'))
			""")
	List<Libro> buscarLibro(
			@Param("buscar") String buscar);
}
