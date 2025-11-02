package com.study.villasofia.request;

import com.study.villasofia.model.Category;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor

public class UpdateProductRequest {

private String name;
private String description;
private Double unitPrice;

private Category category;

}
