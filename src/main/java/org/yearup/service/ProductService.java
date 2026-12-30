package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Business logic for searching and managing products.
 */
@Service
public class ProductService
{
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    /**
     * Search products using any combination of the optional filters.
     * Do not filter by featured status: non-featured products must also appear.
     */
    public List<Product> search(Integer categoryId, BigDecimal minPrice, BigDecimal maxPrice, String subCategory)
    {
        List<Product> products = categoryId != null
                ? productRepository.findByCategoryId(categoryId)
                : productRepository.findAll();

        return products.stream()
                .filter(product -> minPrice == null || product.getPrice().compareTo(minPrice) >= 0)
                .filter(product -> maxPrice == null || product.getPrice().compareTo(maxPrice) <= 0)
                .filter(product -> subCategory == null || subCategory.isBlank()
                        || subCategory.equalsIgnoreCase(product.getSubCategory()))
                .toList();
    }

    // Return every product assigned to one category.
    public List<Product> listByCategoryId(int categoryId)
    {
        return productRepository.findByCategoryId(categoryId);
    }

    // Find one product; null indicates that the ID does not exist.
    public Product getById(int productId)
    {
        return productRepository.findById(productId).orElse(null);
    }

    // Save a new product and let the database generate its ID.
    public Product create(Product product)
    {
        product.setProductId(0);
        return productRepository.save(product);
    }

    // Update all editable fields, including stock, on the existing record.
    public Product update(int productId, Product product)
    {
        Product existing = productRepository.findById(productId).orElseThrow();

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setCategoryId(product.getCategoryId());
        existing.setDescription(product.getDescription());
        existing.setSubCategory(product.getSubCategory());
        existing.setStock(product.getStock()); // Important: persist the edited inventory quantity.
        existing.setFeatured(product.isFeatured());
        existing.setImageUrl(product.getImageUrl());

        return productRepository.save(existing);
    }

    // Delete a product by its database ID.
    public void delete(int productId)
    {
        productRepository.deleteById(productId);
    }
}
