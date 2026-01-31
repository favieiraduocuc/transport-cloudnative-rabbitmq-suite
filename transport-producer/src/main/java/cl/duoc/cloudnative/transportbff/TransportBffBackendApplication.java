package cl.duoc.cloudnative.transportbff;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class TransportBffBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(TransportBffBackendApplication.class, args);
    }
}
