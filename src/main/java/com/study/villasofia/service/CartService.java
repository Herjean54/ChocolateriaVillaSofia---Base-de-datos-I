package com.study.villasofia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Cart;
import com.study.villasofia.repository.CartRepository;

import com.study.villasofia.service.impl.ICartService;

@Service
public class CartService implements ICartService {

@Autowired
private CartRepository cartRepository;



@Override
public void createCart(Cart cart) {

    
cartRepository.save(cart);
      
    }



@Override
public Cart findCart(Long idCart) {
   Cart cart=cartRepository.findById(idCart).orElseThrow(()->new NotFoundExeption("El id: "+ idCart +" no fue encontrado"));
    return cart;
}



    
}
