package jpa1.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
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

    @Column(name="email", unique = true)
    private String email;

    @Transient
    private LocalDate date;

    public Student(String name, String surname, BigDecimal avgGrade,  LocalDate date,  String email) {
        this.name = name;
        this.surname = surname;
        this.avgGrade = avgGrade;
        this.date = date;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", avgGrade=" + avgGrade + '\'' +
                ", date=" + date +
                '}';
    }


}
