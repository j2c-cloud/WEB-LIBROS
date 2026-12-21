package BuscadorLibro.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import BuscadorLibro.Repository.LibroRepository;
import BuscadorLibro.model.Libro;

import java.util.List;

@Controller
public class LibroController {

	private final LibroRepository repository;
	
	public LibroController(LibroRepository repository) 
	{
		this.repository=repository;
	}
	
	@GetMapping("/")
	
	public String inicio(@RequestParam(required=false,defaultValue="") String buscar,Model model) 
	{
		List<Libro> resultados;
		if(buscar.isEmpty())
		{
			resultados=repository.findAll();
		}
		else 
		{
			resultados=repository.buscarLibro(buscar);
		}
		
		model.addAttribute("libros",resultados);
		model.addAttribute("buscar",buscar);
		model.addAttribute("total",resultados.size());
		
		return "index";
	} 
	@PostMapping("/eliminar/{id}")
	public String eliminar(@PathVariable Long id) 
	{
		repository.deleteById(id);
		return "redirect:/";
	}
	@PostMapping("/actualizar/{id}")
	public String actualizar(@PathVariable Long id,
	                         @RequestParam String titulo,
	                         @RequestParam String genero,
	                         @RequestParam String autor)
	{
		Libro lib = repository.findById(id).orElseThrow();
		lib.setTitulo(titulo);
		lib.setGenero(genero);
		lib.setAutor(autor);
		repository.save(lib);
		return "redirect:/";
	}
	@PostMapping("/nuevo")
	public String nuevo(@RequestParam String titulo,
	                    @RequestParam String genero,
	                    @RequestParam String autor)
	{
		Libro lib = new Libro();
		lib.setTitulo(titulo);
		lib.setGenero(genero);
		lib.setAutor(autor);
		repository.save(lib);
		return "redirect:/";
	}
}
