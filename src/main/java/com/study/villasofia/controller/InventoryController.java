package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.Inventory;
import com.study.villasofia.service.InventoryService;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/inventory")
public class InventoryController {


@Autowired 
private InventoryService inventoryService;

@PostMapping("/create")
public ResponseEntity<Void>createInventory(@RequestBody Inventory inventory,Long idProduct){

inventoryService.createInventory(inventory,idProduct);

return new ResponseEntity<>(HttpStatus.CREATED);

}







}
