package parking.example.parking;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import parking.example.parking.model.ParkingSlot;
import parking.example.parking.repository.ParkingSlotRepository;

@SpringBootApplication
public class ParkingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParkingApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ParkingSlotRepository repository) {
        return args -> {
            // Only create slots if the table is empty
            if (repository.count() == 0) {
                for (int i = 1; i <= 10; i++) {
                    repository.save(new ParkingSlot(i));
                }
                System.out.println(">>> 10 Parking Slots initialized in Database.");
            }
        };
    }
}