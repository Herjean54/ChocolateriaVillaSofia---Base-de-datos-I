package com.study.villasofia.model;

import com.study.villasofia.enums.WarehouseEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@RequiredArgsConstructor

@Table(name="inventories")
public class Inventory {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long idInventory;

@OneToOne
private Product product;

private Integer stock;


@Enumerated(EnumType.STRING)
private WarehouseEnum warehouse;


}
