package com.study.villasofia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Product;
import com.study.villasofia.repository.ProductRepository;
import com.study.villasofia.request.UpdateProductRequest;
import com.study.villasofia.service.impl.IProductService;

@Service
public class ProductService implements IProductService {

@Autowired
private ProductRepository productRepository;

@Override
public void craeteProduct(Product product) {
  
productRepository.save(product);



   
}

@Override
public Product deletedProduct(Long id) {
  
    productRepository.deleteById(id);
    return null;
}

@Override
@Transactional
public Product editProduct(Long id, UpdateProductRequest updateProductRequest) {

  Product product=this.findProduct(id);

  if(product.getName()!=null){

    product.setName(updateProductRequest.getName());
  }

  if(product.getDescription()!=null){

    product.setDescription(updateProductRequest.getDescription());
  }

if(product.getUnitPrice()!=null){

product.setUnitPrice(updateProductRequest.getUnitPrice());

  }

  if(product.getCategory()!=null){

    product.setCategory(updateProductRequest.getCategory());
  }

  productRepository.save(product);
    
    return product;
}

@Override
public List<Product> getAll() {
  
List<Product>listProducts=productRepository.findAll();

    return listProducts;
}

@Override
public Product findProduct(Long id) {
    Product product=productRepository.findById(id).orElseThrow(()->new NotFoundExeption("El id: "+ id +" no fue encontrado"));

    return product;
}



}
