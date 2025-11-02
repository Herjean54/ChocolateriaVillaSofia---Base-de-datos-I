package com.study.villasofia.service.impl;

import java.util.List;

import com.study.villasofia.model.User;

public interface IUserService {

public User createUser(User user);
public User findUser(Long idUser);
public void deleteUser(Long idUser);
public List<User>listUsers();

public User editUser(Long idUser, User user);


}
