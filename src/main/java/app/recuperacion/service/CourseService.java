package app.recuperacion.service;

import app.recuperacion.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {

    // Crear o actualizar un curso
    Course save(Course course);

    // Obtener un curso por su ID
    Optional<Course> findById(Long id);

    // Obtener todos los cursos
    List<Course> findAll();

    // Eliminar un curso por su ID
    void deleteById(Long id);
}