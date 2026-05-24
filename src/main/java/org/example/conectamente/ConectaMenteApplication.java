package org.example.conectamente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ConectaMenteApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConectaMenteApplication.class, args);
    }

}
