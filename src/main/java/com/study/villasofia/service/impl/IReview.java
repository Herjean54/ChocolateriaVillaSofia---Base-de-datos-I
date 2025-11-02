package com.study.villasofia.service.impl;

import com.study.villasofia.model.Review;

public interface IReview {

    public void createReview(Review review,Long idUser,Long idProduct);

}
