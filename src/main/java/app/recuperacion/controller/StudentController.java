package app.recuperacion.controller;

import app.recuperacion.entity.Student;
import app.recuperacion.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Crear o actualizar estudiante
    @PostMapping
    public Student crearEstudiante(@RequestBody Student student) {
        return studentService.save(student);
    }

    // Listar todos los estudiantes
    @GetMapping
    public List<Student> listarEstudiantes() {
        return studentService.findAll();
    }

    // Obtener estudiante por ID
    @GetMapping("/{id}")
    public Optional<Student> obtenerEstudiantePorId(@PathVariable Long id) {
        return studentService.findById(id);
    }

    // Actualizar estudiante por ID
    @PutMapping("/{id}")
    public Student actualizarEstudiante(@PathVariable Long id, @RequestBody Student student) {
        student.setStudentId(id);  // Aseguramos que el ID se mantenga al actualizar
        return studentService.save(student);
    }

    // Eliminar estudiante por ID
    @DeleteMapping("/{id}")
    public void eliminarEstudiante(@PathVariable Long id) {
        studentService.deleteById(id);
    }
}