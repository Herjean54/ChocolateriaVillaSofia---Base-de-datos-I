package com.study.villasofia.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.study.villasofia.model.User;
import com.study.villasofia.service.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/user")
public class UserController {

@Autowired
private UserService userService;


@PostMapping("/create")
public ResponseEntity<User>createUser(@RequestBody User user){

return new ResponseEntity<>(userService.createUser(user),HttpStatus.CREATED);

}

@GetMapping("/find/{idUser}")
public ResponseEntity<User>createUser(@PathVariable Long idUser){

return new ResponseEntity<>(userService.findUser(idUser),HttpStatus.FOUND);

}

@GetMapping("/find/all")
public ResponseEntity<List<User>>listsUsers(){


    return new ResponseEntity<>(userService.listUsers(),HttpStatus.FOUND);
}

@DeleteMapping("/deleted/{idUser}")
public ResponseEntity<Void>deletedUser(@PathVariable Long idUser){

userService.deleteUser(idUser);

return new ResponseEntity<>(HttpStatus.OK);

}


@PatchMapping("/edit/{idUser}")
public ResponseEntity<User>editUser(@PathVariable Long idUser,@RequestBody User user){

User updatUser=userService.editUser(idUser,user);


return new ResponseEntity<>(updatUser,HttpStatus.OK);


}

    }
