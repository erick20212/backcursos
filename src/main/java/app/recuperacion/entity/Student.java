package app.recuperacion.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Student")
@Data // Lombok genera automáticamente getters, setters, toString, equals, hashCode y un constructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "StudentId")
    private Long studentId;

    @Column(name = "Name")
    private String name;

    @Column(name = "Email")
    private String email;
}