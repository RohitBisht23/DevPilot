package devPilot.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

    public static void main(String[] args) {

        System.out.println(
                "Java TimeZone: " + java.util.TimeZone.getDefault().getID()
        );

        SpringApplication.run(BackendApplication.class, args);
    }
}