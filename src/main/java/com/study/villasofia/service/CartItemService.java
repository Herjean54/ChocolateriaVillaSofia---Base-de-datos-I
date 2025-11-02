package com.study.villasofia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Cart;
import com.study.villasofia.model.CartItem;
import com.study.villasofia.model.Product;
import com.study.villasofia.model.User;
import com.study.villasofia.repository.CartItemRepository;
import com.study.villasofia.repository.CartRepository;
import com.study.villasofia.repository.ProductRepository;
import com.study.villasofia.repository.UserRepository;
import com.study.villasofia.request.CreateCartItemRequest;
import com.study.villasofia.response.CartItemResponse;
import com.study.villasofia.service.impl.ICartItemService;

@Service
public class CartItemService implements ICartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;


    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired 
    private UserRepository userRepository;

    @Override
    @Transactional
    public CartItemResponse createCartItem(CreateCartItemRequest cartItemRequest,Long idUser,Long idCart) {
        
    User user =userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser+" no fue encontrado"));

  List<Long>longs=cartItemRequest.getListProducts();
  List<Product>products=productRepository.findAllById(longs);

if (products.isEmpty()) {
            throw new NotFoundExeption("No se encontraron productos con los IDs proporcionados");
}


Cart cart =cartRepository.findById(idCart).orElseThrow(()->new NotFoundExeption("El id: "+ idCart +" no fue encontrado"));



if (!cart.getUser().getIdUser().equals(user.getIdUser())) {
    throw new NotFoundExeption("El carrito no pertenece al usuario con id: " + idUser);
}



double subtotal=0;
  
 for (Product product : products) {
        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setProduct(product); //  solo producto por CartItem
        cartItem.setQuantity(cartItemRequest.getQuantity()); 
        
        // Calcular precio para este item
        double itemSubtotal = product.getUnitPrice() * cartItemRequest.getQuantity();
        subtotal += itemSubtotal;
        
        cartItemRepository.save(cartItem);
    }

    

    double iva=(subtotal*0.19)+subtotal;

CartItemResponse cartItemResponse=new CartItemResponse();
cartItemResponse.setTotal(subtotal);
cartItemResponse.setTotalIva(iva);




return cartItemResponse;
        
    }

    

}
