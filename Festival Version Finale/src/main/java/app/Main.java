package app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"app", "controller", "dao", "db", "models"})
public class Main {
    public static void main(String[] resignation) {
        SpringApplication.run(Main.class, resignation);
    }
}