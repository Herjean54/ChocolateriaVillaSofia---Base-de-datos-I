package com.study.villasofia.service.impl;


import com.study.villasofia.request.CreateCartItemRequest;
import com.study.villasofia.response.CartItemResponse;

public interface ICartItemService {


    public CartItemResponse createCartItem(CreateCartItemRequest cartItemRequest, Long idUser, Long idCart);

}
