package app.recuperacion.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Course")
@Data // Lombok genera getters, setters, toString, equals, hashCode, etc.
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CourseId")
    private Long courseId;

    @Column(name = "Name")
    private String name;

    @Column(name = "Teacher")
    private String teacher;
}