package com.rays.form;

import java.sql.Date;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.UserDTO;

public class UserForm extends BaseForm {

	@NotEmpty(message = "First Name is required")
	@Pattern(regexp = "^[^-\\s][\\p{L} .'-]+$", message = "First name contain alphabates only")
	private String firstName;
	@NotEmpty(message = "Last Name is required")
	@Pattern(regexp = "^[^-\\s][\\p{L} .'-]+$", message = "Last name contain alphabates only")
	private String lastName;
	@NotEmpty(message = "login is required")
	@Email(message = "Invalid email formate")
	private String login;
	@NotEmpty(message = "password is required")
	@Size(min = 8 ,max = 12, message = "password must contain atleast 8 and atmax 12 characters")
	private String password;
	@NotNull(message = "role Id is required")
	private Long roleId;
	@NotNull(message = "dob is required")
	private Date dob;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}


	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}
	
	@Override
	public BaseDTO getDto() {
		
		UserDTO dto = (UserDTO) initDto(new UserDTO());
		
		dto.setFirstName(firstName);
		dto.setLastName(lastName);
		dto.setLogin(login);
		dto.setPassword(password);
		dto.setRoleId(roleId);
		dto.setDob(dob);
		
		return dto;
	}

}
