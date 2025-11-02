package com.study.villasofia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.study.villasofia.model.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long>  {

}
