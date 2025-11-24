package app.recuperacion.repository;

import app.recuperacion.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Aquí puedes agregar métodos personalizados si es necesario, por ejemplo:
    // List<Course> findByTeacher(String teacher);
}