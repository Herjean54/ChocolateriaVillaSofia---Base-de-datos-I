package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.Cart;
import com.study.villasofia.service.CartService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/cart")
public class CartController {

@Autowired
private CartService cartService;

@PostMapping("/create")
    public ResponseEntity<Void>createCart(@RequestBody Cart cart){

        cartService.createCart(cart);

    return new ResponseEntity<>(HttpStatus.CREATED);

    }


@GetMapping("/find/{idCart}")
public ResponseEntity<Cart>findCart(@PathVariable Long idCart){

return new ResponseEntity<>(cartService.findCart(idCart),HttpStatus.FOUND);

}



}
