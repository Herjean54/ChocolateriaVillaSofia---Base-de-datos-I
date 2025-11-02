package com.study.villasofia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Category;
import com.study.villasofia.repository.CategoryRepository;
import com.study.villasofia.service.impl.ICategoryService;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category createCategory(Category category) {
        
         categoryRepository.save(category);

        return category;
    }

    @Override
    public Category findCategory(Long idCategory) {
      

Category category=categoryRepository.findById(idCategory).orElseThrow(()->new NotFoundExeption("El id: "+ idCategory +" no fue encontrado"));

        return category;
    }



    
    

}
