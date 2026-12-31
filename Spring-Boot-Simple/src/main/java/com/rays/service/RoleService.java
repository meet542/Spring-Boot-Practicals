package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.RoleDAO;
import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

@Service
@Transactional
public class RoleService {

	@Autowired
	private RoleDAO roleDao;

	@Transactional(propagation = Propagation.REQUIRED)
	public Long add(RoleDTO dto) {
		RoleDTO existDTO = findByName(dto.getName());

		if (existDTO != null) {
			throw new RuntimeException("role name is already exist");
		}

		roleDao.add(dto);
		return dto.getId();
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void update(RoleDTO dto) {
		RoleDTO existDTO = findByName(dto.getName());

		if (existDTO != null && existDTO.getId() != dto.getId()) {
			throw new RuntimeException("role name is already exist");
		}

		roleDao.update(dto);
	}

	@Transactional(propagation = Propagation.REQUIRED)
	public void delete(Long id) {
		roleDao.delete(id);
	}

	@Transactional(readOnly = true)
	public RoleDTO findByPk(Long pk) {
		RoleDTO dto = roleDao.FindByPk(pk);
		return dto;
	}

	@Transactional(readOnly = true)
	public RoleDTO findByName(String name) {
		RoleDTO dto = roleDao.findByName(name);
		return dto;
	}

	@Transactional(readOnly = true)
	public List<RoleDTO> search(RoleDTO dto, int pageNo, int pageSize) {
		return roleDao.search(dto, pageNo, pageSize);
	}

}
