package com.study.villasofia.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.Product;
import com.study.villasofia.model.Review;
import com.study.villasofia.model.User;
import com.study.villasofia.repository.ProductRepository;
import com.study.villasofia.repository.ReviewRepository;
import com.study.villasofia.repository.UserRepository;
import com.study.villasofia.service.impl.IReview;

@Service
public class ReviewService implements IReview {


@Autowired
private ReviewRepository reviewRepository;

@Autowired 
private UserRepository userRepository;

@Autowired
private ProductRepository productRepository;


    @Override
public void createReview(Review review, Long idUser, Long idProduct) {
       
User user =userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser+" no fue encontrado"));

Product product =productRepository.findById(idProduct).orElseThrow(()->new NotFoundExeption("El id: "+ idUser+" no fue encontrado"));

 reviewRepository.save(review);

        
    }










}
