package com.springboot.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.entity.Employee;
import com.springboot.service.Employee_Service;

@RestController
public class Employee_Controller {
	
	@Autowired
	Employee_Service service;

	@PostMapping("/addemp")
	public String insertData(@RequestBody Employee e) {
		String msg = service.insertData(e);
		return msg;
	}

	@DeleteMapping("/removeemp/{id}")
	public String deleteData(@PathVariable int id) {
		String msg = service.deleteData(id);
		return msg;
	}

	@PutMapping("/updateemp/{id}")
	public String updateData(@RequestBody Employee e, @PathVariable int id) {
		String msg = service.updateData(e, id);
		return msg;
	}

	@GetMapping("/fetchEmpData")
	public List<Employee> getAllData() {
		List<Employee> list = service.getAllData();
		return list;
	}

	@GetMapping("/singleEmpRecord")
	public Employee getSingleData(@RequestParam int id) {
		Employee e1 = service.getSingleData(id);
		return e1;
	}
}
