package com.study.villasofia.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor


@Table(name="users")
public class User {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idUser;

private String name;
private String phone;
private String email;
private String password;



@OneToMany(mappedBy="user",cascade = CascadeType.REMOVE)
@JsonIgnore
private List<Cart> cart;

@OneToMany(mappedBy="user",cascade = CascadeType.REMOVE)
@JsonIgnore
private List<Review>listReviews;

@OneToMany(mappedBy="user",cascade = CascadeType.REMOVE)
@JsonIgnore
private List<Order>listOrders;
    
}
