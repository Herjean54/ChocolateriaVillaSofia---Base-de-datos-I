package com.study.villasofia.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter    
@RequiredArgsConstructor

@Table(name="detail_order")
public class DetailOrder {

    @EmbeddedId
    private DetailOrderId id;
    
    @ManyToOne
    @MapsId("idUser")
    @JoinColumn(name = "id_user")
    private User user;
    
    @ManyToOne
    @MapsId("idOrder")
    @JoinColumn(name = "id_order")
    private Order order;

}
