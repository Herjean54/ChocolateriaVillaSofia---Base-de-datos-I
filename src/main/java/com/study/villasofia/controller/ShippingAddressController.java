package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.ShippingAddress;
import com.study.villasofia.service.ShippingAddressService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/address")
public class ShippingAddressController {


@Autowired
private ShippingAddressService shippingAddressService;

@PostMapping("/create/{idUser}")
public ResponseEntity<Void>createShppinAddress(@RequestBody ShippingAddress shippingAddress,@PathVariable Long idUser){


shippingAddressService.createShippingAddress(shippingAddress,idUser);

    return new ResponseEntity<>(HttpStatus.CREATED);
}



}
