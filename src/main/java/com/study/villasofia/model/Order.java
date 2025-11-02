package com.study.villasofia.model;

import java.lang.Thread.State;
import java.time.LocalDateTime;

import com.study.villasofia.enums.MethodPayment;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor

@Table(name="orders")
public class Order {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idOrder;

@Enumerated(EnumType.STRING)
private State state;


private LocalDateTime date;

@ManyToOne
@JoinColumn(name="id_user")
private User user;


@OneToOne
@JoinColumn(name="id_shippingAddress")
private ShippingAddress shippingAddress;

private Integer totalPrice;

private MethodPayment methodPayment;



}
