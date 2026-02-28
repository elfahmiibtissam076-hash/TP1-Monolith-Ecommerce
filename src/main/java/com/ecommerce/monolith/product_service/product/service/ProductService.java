
package com.ecommerce.monolith.product_service.product.service;


import com.ecommerce.monolith.product_service.product.model.Product;
import com.ecommerce.monolith.product_service.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Injection par constructeur (recommandé)
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // 1. Récupérer tous les produits
    public List<Product> getAll() {
        return repository.findAll();
    }

    // 2. Récupérer un produit par son ID
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
    }

    // 3. Créer un nouveau produit
    public Product create(Product product) {
        return repository.save(product);
    }

    // 4. Mettre à jour un produit existant
    public Product update(Long id, Product productDetails) {
        Product product = getById(id); // On vérifie d'abord s'il existe

        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());

        // Si tu as ajouté Category dans l'exercice final :
        if (productDetails.getCategory() != null) {
            product.setCategory(productDetails.getCategory());
        }

        return repository.save(product);
    }

    // 5. Supprimer un produit
    public void delete(Long id) {
        Product product = getById(id); // On vérifie s'il existe avant de supprimer
        repository.delete(product);
    }
}