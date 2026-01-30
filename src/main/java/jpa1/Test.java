package jpa1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jpa1.entity.Student;
import jpa1.repository.StudentRepository;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Data
@Component
public class Test {

    private final EntityManagerFactory entityManagerFactory;


    public void addNew() {

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EntityTransaction transaction = entityManager.getTransaction();

        transaction.begin();

        Student student = new Student("z", "s", BigDecimal.valueOf(5));
        entityManager.persist(student);

        transaction.commit();
    }

}
