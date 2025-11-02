package com.study.villasofia.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor

public class CartItemResponse {

    private Double total;
    private Double totalIva;

}
