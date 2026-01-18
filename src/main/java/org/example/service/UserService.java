package org.example.service;

import java.util.List;

import org.example.entity.User;

public interface UserService {

	
	public User getUser(String name,String password);
	
	
	public User getUser(String name);
	
	
	public List<User> list();
}
