
package com.ecommerce.monolith.product_service.product.model;

import com.ecommerce.monolith.product_service.product.model.Product;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "categories")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // علاقة OneToMany: فئة واحدة يمكن أن تضم عدة منتجات
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;
}