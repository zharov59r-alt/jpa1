package jpa1.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@Entity
@Table(name = "student", schema = "jdbc1")
@SequenceGenerator(name = "s_student_id", sequenceName = "s_student_id", schema="jdbc1", allocationSize = 1)
public class Student {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "s_student_id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="surname")
    private String surname;

    @Column(name="avg_grade")
    private java.math.BigDecimal avgGrade;

    public Student(String name, String surname, BigDecimal avgGrade) {
        this.name = name;
        this.surname = surname;
        this.avgGrade = avgGrade;
    }
}
