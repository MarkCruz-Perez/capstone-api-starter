package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.repository.ShoppingCartRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(
            ShoppingCartRepository shoppingCartRepository,
            ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    // Build a customer's cart using saved cart rows and product information.
    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> rows =
                shoppingCartRepository.findByUserId(userId);

        for (CartItem row : rows)
        {
            Product product = productService.getById(row.getProductId());

            if (product != null)
            {
                ShoppingCartItem item = new ShoppingCartItem();
                item.setProduct(product);
                item.setQuantity(row.getQuantity());
                item.setDiscountPercent(BigDecimal.ZERO);

                cart.add(item);
            }
        }

        return cart;
    }

    // Add one product, or increase its quantity if already in the cart.
    @Transactional
    public ShoppingCart addProduct(int userId, int productId)
    {
        Product product = getAvailableProduct(productId);

        CartItem row =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId);

        int quantity = row == null ? 1 : row.getQuantity() + 1;

        validateQuantity(quantity, product);

        if (row == null)
        {
            row = new CartItem();
            row.setUserId(userId);
            row.setProductId(productId);
        }

        row.setQuantity(quantity);
        shoppingCartRepository.save(row);

        return getByUserId(userId);
    }

    // Update the quantity of a product already in the cart.
    @Transactional
    public ShoppingCart updateQuantity(
            int userId, int productId, int quantity)
    {
        Product product = getAvailableProduct(productId);

        CartItem row =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId);

        if (row == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product is not in the cart.");
        }

        validateQuantity(quantity, product);

        row.setQuantity(quantity);
        shoppingCartRepository.save(row);

        return getByUserId(userId);
    }

    // Remove all products from the customer's cart.
    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);

        return new ShoppingCart();
    }

    // Find a product or return a 404 response.
    private Product getAvailableProduct(int productId)
    {
        Product product = productService.getById(productId);

        if (product == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found.");
        }

        return product;
    }

    // Prevent invalid quantities and purchases above available stock.
    private void validateQuantity(int quantity, Product product)
    {
        if (quantity < 1)
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be at least 1.");
        }

        if (quantity > product.getStock())
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Requested quantity exceeds available stock.");
        }
    }
}

