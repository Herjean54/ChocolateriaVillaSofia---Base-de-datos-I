package com.study.villasofia.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor

@Embeddable
public class DetailOrderId implements Serializable {


    private Long idUser;
    private Long idOrder;
  @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetailOrderId that = (DetailOrderId) o;
        return Objects.equals(idUser, that.idUser) && 
               Objects.equals(idOrder, that.idOrder);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(idUser, idOrder);
    }

}
