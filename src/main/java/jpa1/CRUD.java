package jpa1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jpa1.entity.Student;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Component
public class CRUD {

    private final EntityManagerFactory entityManagerFactory;

    public void insert() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = new Student("z", "s", BigDecimal.valueOf(5), LocalDate.now(), "qwe");
                entityManager.persist(student);

                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }

    public void find() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {


            Student student = entityManager.find(Student.class, 3);


            System.out.println(student);

        }

    }


    public void update() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = entityManager.find(Student.class, 3);
                System.out.println(student);

                student.setName("z1");


                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }




    public void remove() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = entityManager.find(Student.class, 4);

                entityManager.remove(student);


                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }



    public void insertTransient() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = new Student("qq", "ww", BigDecimal.valueOf(5), LocalDate.now(), "qwe");
                entityManager.persist(student);

                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }


}
