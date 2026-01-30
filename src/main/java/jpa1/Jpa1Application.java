package jpa1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.security.PublicKey;

@SpringBootApplication
public class Jpa1Application {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Jpa1Application.class, args);
        Test test = context.getBean(Test.class);
        test.addNew();

    }

}
