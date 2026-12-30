package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.*;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(
            ShoppingCartService shoppingCartService,
            UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    // View the logged-in customer's cart.
    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        return shoppingCartService.getByUserId(
                getCurrentUserId(principal));
    }

    // Add a product to the cart.
    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(
            @PathVariable int productId,
            Principal principal)
    {
        ShoppingCart cart = shoppingCartService.addProduct(
                getCurrentUserId(principal), productId);

        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    // Update the quantity of an existing cart item.
    @PutMapping("/products/{productId}")
    public ShoppingCart updateQuantity(
            @PathVariable int productId,
            @RequestBody ShoppingCartItem item,
            Principal principal)
    {
        return shoppingCartService.updateQuantity(
                getCurrentUserId(principal),
                productId,
                item.getQuantity());
    }

    // Empty the customer's cart.
    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        return shoppingCartService.clearCart(
                getCurrentUserId(principal));
    }

    // Identify the currently logged-in customer.
    private int getCurrentUserId(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        if (user == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Authenticated user was not found.");
        }

        return user.getId();
    }

