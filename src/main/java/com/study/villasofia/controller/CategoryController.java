package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.Category;
import com.study.villasofia.service.impl.ICategoryService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/category")

public class CategoryController {

    @Autowired
private ICategoryService categoryService;

@PostMapping("/create")
public ResponseEntity<Category>createCategory(@RequestBody Category category){


return new ResponseEntity<>(categoryService.createCategory(category),HttpStatus.CREATED);


}

@GetMapping("/find/{idCategory}")
public ResponseEntity<Category>findCategory(@PathVariable Long idCategory){

return new ResponseEntity<>(categoryService.findCategory(idCategory),HttpStatus.FOUND);

}



}
