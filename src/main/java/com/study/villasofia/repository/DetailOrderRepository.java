package com.study.villasofia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.study.villasofia.model.DetailOrder;
import com.study.villasofia.model.DetailOrderId;

@Repository
public interface DetailOrderRepository extends JpaRepository<DetailOrder,DetailOrderId> {

}
