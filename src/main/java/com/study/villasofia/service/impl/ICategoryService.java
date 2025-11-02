package com.study.villasofia.service.impl;

import com.study.villasofia.model.Category;

public interface ICategoryService {

    public Category createCategory(Category category);
    public Category findCategory(Long idCategory);

}
