package com.study.villasofia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.Product;
import com.study.villasofia.request.UpdateProductRequest;
import com.study.villasofia.service.impl.IProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;





@RestController
@RequestMapping("/product")
public class ProductController {

@Autowired
private IProductService productService;

@GetMapping("/getAll")
public ResponseEntity<List<Product>>getAll(){

List<Product> listProducts=productService.getAll();

return new ResponseEntity<>(listProducts,HttpStatus.OK);

}

@GetMapping("/get/{id}")
public ResponseEntity<Product>findProduct(@PathVariable Long id){

    Product product=productService.findProduct(id);

    return new ResponseEntity<>(product,HttpStatus.FOUND);
}


@PostMapping("/create")
public ResponseEntity<Product>createProduct(@RequestBody Product product){

    productService.craeteProduct(product);

    return new ResponseEntity<>(HttpStatus.CREATED);
}

@DeleteMapping("/delete/{id}")
public ResponseEntity<Void>deletedProduct(@PathVariable Long id){
    productService.deletedProduct(id);

    return new ResponseEntity<>(HttpStatus.OK);
}
    
      
       
@PatchMapping("/edit/{id}")
public ResponseEntity<Void>editProduct(@PathVariable Long id,@RequestBody UpdateProductRequest updateProductRequest){

    productService.editProduct(id,updateProductRequest);

return new ResponseEntity<>(HttpStatus.OK);


}



}
