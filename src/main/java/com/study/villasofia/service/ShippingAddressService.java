package com.study.villasofia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.ShippingAddress;
import com.study.villasofia.model.User;
import com.study.villasofia.repository.ShippingAddressRepository;
import com.study.villasofia.repository.UserRepository;
import com.study.villasofia.service.impl.IShippingAddress;


@Service
public class ShippingAddressService implements IShippingAddress {

    @Autowired
    private ShippingAddressRepository shippingAddressRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void createShippingAddress(ShippingAddress shippingAddress,Long idUser) {
       
 User user =userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser+" no fue encontrado"));




shippingAddressRepository.save(shippingAddress);


        
    }

    

}
