package com.study.villasofia.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor

@Table(name="shippinAddresses")
public class ShippingAddress {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idAddress;


private String country;
private String city;
private String codePostal;
private String neighborhood;

@OneToOne
@JoinColumn(name="id_User")
private User user;


}
