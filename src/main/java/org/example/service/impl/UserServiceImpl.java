package org.example.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.example.dao.UserRepository;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

	@Resource
	private UserRepository userRepository;

	@Override
	public User getUser(String name, String password) {
		return this.userRepository.findByNameAndPassword(name, password);
	}

	@Override
	public User getUser(String name) {
		return this.userRepository.findByName(name);
	}

	@Override
	public List<User> list() {
		return (List<User>) this.userRepository.findAll();
	}

}
