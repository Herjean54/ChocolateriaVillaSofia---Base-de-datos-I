package com.study.villasofia.service.impl;

import java.util.List;

import com.study.villasofia.model.Product;
import com.study.villasofia.request.UpdateProductRequest;

public interface IProductService {

public void craeteProduct(Product product);
public Product deletedProduct(Long id);
public Product editProduct(Long id, UpdateProductRequest updateProductRequest);
public List<Product>getAll();
public Product findProduct(Long id);



}
