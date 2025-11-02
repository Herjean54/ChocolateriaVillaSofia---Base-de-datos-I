package com.study.villasofia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.Review;
import com.study.villasofia.service.ReviewService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/review")
public class ReviewController {

@Autowired
private ReviewService reviewService;

   @PostMapping("/create/{idUser}/{idProduct}")
    public ResponseEntity<Void>createReview(@RequestBody Review review,Long idUser,Long idProduct){


reviewService.createReview(review,idUser,idProduct);


return new ResponseEntity<>(HttpStatus.CREATED);
    }

}
