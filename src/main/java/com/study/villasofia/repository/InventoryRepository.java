package com.study.villasofia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.study.villasofia.model.Inventory;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory,Long> {

}
