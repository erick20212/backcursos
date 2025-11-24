package app.recuperacion.controller;

import app.recuperacion.entity.Course;
import app.recuperacion.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "*")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Crear o actualizar curso
    @PostMapping
    public Course crearCurso(@RequestBody Course course) {
        return courseService.save(course);
    }

    // Listar todos los cursos
    @GetMapping
    public List<Course> listarCursos() {
        return courseService.findAll();
    }

    // Obtener curso por ID
    @GetMapping("/{id}")
    public Optional<Course> obtenerCursoPorId(@PathVariable Long id) {
        return courseService.findById(id);
    }

    // Actualizar curso por ID
    @PutMapping("/{id}")
    public Course actualizarCurso(@PathVariable Long id, @RequestBody Course course) {
        course.setCourseId(id);  // Aseguramos que el ID se mantenga al actualizar
        return courseService.save(course);
    }

    // Eliminar curso por ID
    @DeleteMapping("/{id}")
    public void eliminarCurso(@PathVariable Long id) {
        courseService.deleteById(id);
    }
}