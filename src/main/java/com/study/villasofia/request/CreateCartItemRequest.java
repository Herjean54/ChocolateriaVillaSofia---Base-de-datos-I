package com.study.villasofia.request;

import java.util.List;



import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@RequiredArgsConstructor


public class CreateCartItemRequest {



private List<Long>listProducts;
private int quantity;








}
