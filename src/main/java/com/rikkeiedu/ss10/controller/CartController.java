package com.rikkeiedu.ss10.controller;

import com.rikkeiedu.ss10.dto.CartItemRequest;
import com.rikkeiedu.ss10.entity.CartItem;
import com.rikkeiedu.ss10.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/cart")

@RequiredArgsConstructor

@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addProduct(
            @Valid
            @RequestBody
            CartItemRequest request
    ){

        log.info(
                "POST /api/cart/add called"
        );

        return cartService.addProduct(
                request
        );

    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ){

        log.info(
                "GET cart userId={}",
                userId
        );

        return cartService.getCart(
                userId
        );

    }

    @GetMapping
    public List<CartItem> getAll(){
        return cartService.getAll();
    }

    @PutMapping("/{id}")
    public CartItem update(
            @PathVariable Long id,
            @RequestBody CartItem item
    ){
        return cartService.update(id,item);
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){
        cartService.delete(id);
    }

}
