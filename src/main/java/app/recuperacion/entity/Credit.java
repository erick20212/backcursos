package app.recuperacion.entity;

import jakarta.persistence.*;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Credit")
@Data // Lombok genera getters, setters, toString, equals, hashCode, etc.
public class Credit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CreditId")
    private Long creditId;

    @ManyToOne
    @JoinColumn(name = "StudentId", referencedColumnName = "StudentId")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "CourseId", referencedColumnName = "CourseId")
    private Course course;

    @Column(name = "Grade")
    private String grade;

    @Column(name = "Attempt")
    private Integer attempt;
} 