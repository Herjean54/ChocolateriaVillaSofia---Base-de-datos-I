package com.study.villasofia.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.study.villasofia.enums.CategoryEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor

@Table(name="categories")
public class Category {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idCategory;

@Enumerated(EnumType.STRING)
private CategoryEnum categoryEnum;

private String description;

@OneToMany(mappedBy="category")
@JsonIgnore
private List<Product>listaProducts;

}
