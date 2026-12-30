package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Unit tests for product search and update behavior.
 */
@ExtendWith(MockitoExtension.class)
class ProductServiceTest
{
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void search_returnsFeaturedAndNonFeaturedProducts()
    {
        // Arrange: both products match, but only one is featured.
        Product featured = new Product(1, "Apples", new BigDecimal("2.99"),
                1, "Fresh apples", "Fruit", 20, true, "");
        Product notFeatured = new Product(2, "Bread", new BigDecimal("3.49"),
                1, "Whole grain bread", "Bakery", 12, false, "");

        when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));

        // Act: no filters should return every product.
        List<Product> results = productService.search(null, null, null, null);

        // Assert: non-featured products must not be silently removed.
        assertEquals(2, results.size());
        verify(productRepository).findAll();
    }

    @Test
    void update_persistsChangedStock()
    {
        // Arrange: database record starts with 5 items in stock.
        Product existing = new Product(1, "Apples", new BigDecimal("2.99"),
                1, "Fresh apples", "Fruit", 5, true, "");
        Product changes = new Product(1, "Apples", new BigDecimal("2.99"),
                1, "Fresh apples", "Fruit", 25, true, "");

        when(productRepository.findById(1)).thenReturn(Optional.of(existing));
        when(productRepository.save(existing)).thenReturn(existing);

        // Act: update the product using the new stock value.
        Product updated = productService.update(1, changes);

        // Assert: the stock value is changed and the entity is saved.
        assertEquals(25, updated.getStock());
        verify(productRepository).save(existing);
    }

    @Test
    void search_appliesPriceAndSubcategoryFilters()
    {
        Product apples = new Product(1, "Apples", new BigDecimal("2.99"),
                1, "Fresh apples", "Fruit", 20, false, "");
        Product bread = new Product(2, "Bread", new BigDecimal("3.49"),
                1, "Whole grain bread", "Bakery", 12, false, "");

        when(productRepository.findAll()).thenReturn(List.of(apples, bread));

        List<Product> results = productService.search(
                null, new BigDecimal("2.00"), new BigDecimal("3.25"), "fruit");

        assertEquals(1, results.size());
        assertEquals("Apples", results.get(0).getName());
    }
}
