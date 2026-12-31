package com.rays.form;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.rays.common.BaseDTO;
import com.rays.common.BaseForm;
import com.rays.dto.RoleDTO;

public class RoleForm extends BaseForm {

	@NotBlank(message = "Role name is required")
	@Pattern(regexp = "^[^-\\s][\\p{L} .'-]+$", message = "Role name contain alphabates only")
	private String name;
	
	@NotBlank(message = "Role description is required")
	@Size(max = 50, message = "Description must not contain more than 50 characters")
	private String description;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public BaseDTO getDto() {

		RoleDTO dto = (RoleDTO) initDto(new RoleDTO());

		dto.setName(name);
		dto.setDescription(description);

		return dto;
	}

}
