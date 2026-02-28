package com.ecommerce.monolith.product_service.product.repository;

import com.ecommerce.monolith.product_service.product.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Cette interface hérite de toutes les méthodes CRUD standards :
    // save(), findAll(), findById(), deleteById(), etc.
}