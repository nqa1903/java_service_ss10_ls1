package com.rikkeiedu.ss10.service;

import com.rikkeiedu.ss10.dto.CartItemRequest;
import com.rikkeiedu.ss10.entity.CartItem;
import com.rikkeiedu.ss10.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository cartRepository;

    public CartItem addProduct(CartItemRequest request){

        log.info(
                "Request add cart: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        Optional<CartItem> optionalCart =
                cartRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        if(optionalCart.isPresent()){

            CartItem item = optionalCart.get();

            item.setQuantity(
                    item.getQuantity() +
                            request.getQuantity()
            );

            log.info(
                    "Update quantity success productId={}, newQuantity={}",
                    item.getProductId(),
                    item.getQuantity()
            );

            return cartRepository.save(item);

        }

        CartItem cartItem = CartItem.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        log.info(
                "Create new cart item productId={}",
                request.getProductId()
        );

        return cartRepository.save(cartItem);

    }

    public List<CartItem> getCart(String userId){

        log.info("Get cart userId={}",userId);

        return cartRepository.findByUserId(userId);

    }

    // CRUD bổ sung

    public List<CartItem> getAll(){
        return cartRepository.findAll();
    }

    public CartItem update(Long id,CartItem item){

        item.setId(id);

        log.info(
                "Update cart id={}",
                id
        );

        return cartRepository.save(item);

    }

    public void delete(Long id){

        log.info(
                "Delete cart id={}",
                id
        );

        cartRepository.deleteById(id);

    }

}