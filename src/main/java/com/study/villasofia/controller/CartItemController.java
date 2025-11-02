package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.request.CreateCartItemRequest;
import com.study.villasofia.response.CartItemResponse;
import com.study.villasofia.service.CartItemService;

@RestController
@RequestMapping("/item")
public class CartItemController {

@Autowired
    private CartItemService cartItemService;

@PostMapping("/create/{idUser}/{idCart}")
    public ResponseEntity<CartItemResponse>createCartItem(@RequestBody CreateCartItemRequest cartItemRequest,@PathVariable Long idUser,@PathVariable Long idCart){

      CartItemResponse cartItemResponse= cartItemService.createCartItem(cartItemRequest,idUser,idCart);

      return new ResponseEntity<>(cartItemResponse,HttpStatus.CREATED);


    }

}
