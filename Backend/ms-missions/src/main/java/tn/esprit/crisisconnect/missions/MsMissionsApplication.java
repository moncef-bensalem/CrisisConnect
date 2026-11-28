package tn.esprit.crisisconnect.missions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsMissionsApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsMissionsApplication.class, args);
    }
}
