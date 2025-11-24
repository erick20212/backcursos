package app.recuperacion.service;

import app.recuperacion.entity.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    // Crear o actualizar un estudiante
    Student save(Student student);

    // Obtener un estudiante por su ID
    Optional<Student> findById(Long id);

    // Obtener todos los estudiantes
    List<Student> findAll();

    // Eliminar un estudiante por su ID
    void deleteById(Long id);
}