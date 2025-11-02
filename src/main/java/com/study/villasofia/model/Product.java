package com.study.villasofia.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor


@Table(name="products")
public class Product {


@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idProduct;

private String name;
private String description;
private Double unitPrice;

@ManyToOne
@JoinColumn(name="id_category")
private Category category;


@OneToMany(mappedBy = "product",cascade = CascadeType.REMOVE)
@JsonIgnore
private List<CartItem> cartItems;

@OneToMany(mappedBy="product",cascade = CascadeType.REMOVE)
@JsonIgnore
private List<Review>listReviews;


}
