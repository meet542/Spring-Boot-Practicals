package com.rays.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.rays.dto.RoleDTO;
import com.rays.dto.UserDTO;

@Repository
public class UserDAO {

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	private RoleDAO roleDAO;

	public void populate(UserDTO dto) {

		RoleDTO rDto = roleDAO.FindByPk(dto.getRoleId());

		dto.setRoleName(rDto.getName());
	}

	public Long add(UserDTO dto) {
		
		populate(dto);

		entityManager.persist(dto);

		return dto.getId();

	}

	public void update(UserDTO dto) {
		
		populate(dto);

		entityManager.merge(dto);

	}

	public void delete(Long id) {

		UserDTO dto = FindByPk(id);

		entityManager.remove(dto);
	}

	public UserDTO FindByPk(Long pk) {

		UserDTO dto = entityManager.find(UserDTO.class, pk);

		return dto;

	}
	
	public UserDTO findByUniqueColumn(String attribute, String value) {

		UserDTO dto = null;

		CriteriaBuilder builder = entityManager.getCriteriaBuilder();

		CriteriaQuery<UserDTO> criteriaQuery = builder.createQuery(UserDTO.class);

		Root<UserDTO> qRoot = criteriaQuery.from(UserDTO.class);

		Predicate condition = builder.equal(qRoot.get(attribute), value);

		criteriaQuery.where(condition);

		TypedQuery<UserDTO> query = entityManager.createQuery(criteriaQuery);

		List<UserDTO> list = query.getResultList();

		if (list.size() == 1) {
			dto = new UserDTO();
			dto = list.get(0);
		}

		return dto;

	}
	
	public UserDTO findByLogin(String login) {
		
		return findByUniqueColumn("login", login);
		
	}

}
