package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.UserDAO;
import com.rays.dto.UserDTO;

@Service
@Transactional
public class UserService {

	@Autowired
	private UserDAO dao;

	@Transactional(propagation = Propagation.REQUIRED)
	public Long add(UserDTO dto) {
		UserDTO existDTO = findByLogin(dto.getLogin());

		if (existDTO != null) {
			throw new RuntimeException("User name is already exist");
		}

		dao.add(dto);
		return dto.getId();

	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(UserDTO dto) {
		UserDTO existDTO = findByLogin(dto.getLogin());
		
		if (existDTO != null) {
			throw new RuntimeException("User name is already exist");
		}
		
		dao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(Long id) {
		dao.delete(id);
	}

	@Transactional(readOnly = true)
	public UserDTO findByPk(Long pk) {
		return dao.FindByPk(pk);
	}

	@Transactional(readOnly = true)
	public UserDTO findByLogin(String login) {
		return dao.findByLogin(login);
	}

}
