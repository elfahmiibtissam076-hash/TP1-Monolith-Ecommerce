package com.ecommerce.monolith.product_service;


import com.ecommerce.monolith.product_service.product.model.Product;
import com.ecommerce.monolith.product_service.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

	// Ce "Bean" est optionnel mais très utile pour tester :
	// Il insère automatiquement des données de test dans pgAdmin au démarrage.
	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(new Product(null, "Ordinateur Dell", "PC Portable i7", new BigDecimal(12000), null));
			productRepository.save(new Product(null, "Souris Gamer", "Souris RGB 16000 DPI", new BigDecimal(500), null));
			productRepository.save(new Product(null, "Clavier Mécanique", "Switch Red", new BigDecimal(800), null));

			System.out.println("--- Données de test insérées avec succès dans PostgreSQL ---");
		};
	}
}