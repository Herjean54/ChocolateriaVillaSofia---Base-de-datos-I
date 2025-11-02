package com.study.villasofia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.study.villasofia.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{

}
