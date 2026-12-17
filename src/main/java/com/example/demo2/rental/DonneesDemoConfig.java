package com.example.demo2.rental;

import com.example.demo2.repository.VehiculeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;

@Configuration
@Profile("dev")
public class DonneesDemoConfig {

    @Bean
    CommandLineRunner chargerVehicules(VehiculeRepository vehiculeRepository) {
        return args -> {
            if (vehiculeRepository.count() > 0) {
                return;
            }

            vehiculeRepository.save(new Vehicule(null, "AB-123-CD", "Renault", "Clio",
                    CategorieVehicule.CITADINE, new BigDecimal("45.00"),
                    StatutVehicule.DISPONIBLE, null, null, null));
            vehiculeRepository.save(new Vehicule(null, "EF-456-GH", "Peugeot", "308",
                    CategorieVehicule.BERLINE, new BigDecimal("62.50"),
                    StatutVehicule.DISPONIBLE, null, null, null));
            vehiculeRepository.save(new Vehicule(null, "JK-789-LM", "Dacia", "Duster",
                    CategorieVehicule.SUV, new BigDecimal("78.00"),
                    StatutVehicule.DISPONIBLE, null, null, null));
        };
    }
}
