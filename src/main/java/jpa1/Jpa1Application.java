package jpa1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Jpa1Application {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Jpa1Application.class, args);
        CRUD crud = context.getBean(CRUD.class);
        crud.insertTransient();

    }

}
