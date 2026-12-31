package com.rays.ctl;

import javax.annotation.PostConstruct;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "Test")
public class TestCtl {

	@GetMapping
	public String get() {
		return "get method";
	}

	@PostMapping
	public String submit() {
		return "submit method";
	}

	@PutMapping
	public String update() {
		return "update method";
	}

	@DeleteMapping
	public String delete() {
		return "delete method";
	}

}
