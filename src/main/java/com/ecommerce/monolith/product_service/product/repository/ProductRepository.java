
package com.ecommerce.monolith.product_service.product.repository;


import com.ecommerce.monolith.product_service.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Si tu veux pouvoir chercher les produits par leur catégorie plus tard :
    List<Product> findByCategoryId(Long categoryId);

    // Si tu veux chercher un produit par son nom exact :
    List<Product> findByNameContainingIgnoreCase(String name);
}