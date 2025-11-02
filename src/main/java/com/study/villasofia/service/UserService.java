package com.study.villasofia.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.villasofia.Exceptions.NotFoundExeption;
import com.study.villasofia.model.User;
import com.study.villasofia.repository.UserRepository;
import com.study.villasofia.service.impl.IUserService;

@Service
public class UserService implements IUserService {


    @Autowired
    public UserRepository userRepository;

    @Override
    public User createUser(User user) {
       
  userRepository.save(user);

        return user;
    }

    @Override
    public User findUser(Long idUser) {
        User user=userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser +" no fue encontrado"));
        return user;
    }

    @Override
    public void deleteUser(Long idUser) {
         User user=userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser +" no fue encontrado"));
       
        userRepository.deleteById(idUser);
        
    }

    @Override
    public List<User> listUsers() {
     
        List<User>listUsers=userRepository.findAll();
        return listUsers;
    }

    @Override
    public User editUser(Long idUser, User user) {
     
User user2=userRepository.findById(idUser).orElseThrow(()->new NotFoundExeption("El id: "+ idUser +" no fue encontrado"));

if(user.getName()!=null){

user2.setName(user.getName());

}

if(user.getEmail()!=null){

user2.setEmail(user.getEmail());

}

if(user.getPhone()!=null){

user2.setPhone(user.getPhone());

}

if(user.getPassword()!=null){

user2.setPassword(user.getPassword());

}

userRepository.save(user2);
        return user2;
    }

    
    

}
