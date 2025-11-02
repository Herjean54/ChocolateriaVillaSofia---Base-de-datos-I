package com.study.villasofia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Inventory;
import com.study.villasofia.model.Product;
import com.study.villasofia.repository.InventoryRepository;
import com.study.villasofia.repository.ProductRepository;
import com.study.villasofia.service.impl.IIventory;

@Service
public class InventoryService implements IIventory{

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void createInventory(Inventory inventory, Long idProduct) {
     
        Product product =productRepository.findById(idProduct).orElseThrow(()->new NotFoundExeption("El id: "+ idProduct+" no fue encontrado"));

inventoryRepository.save(inventory);
    }



    

}
