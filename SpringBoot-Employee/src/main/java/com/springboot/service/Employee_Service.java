package com.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.dao.Employee_Dao;
import com.springboot.entity.Employee;

@Service
public class Employee_Service {
	
	@Autowired
	Employee_Dao dao;

	public String insertData(Employee e) {
		String msg = dao.insertData(e);
		return msg;
	}

	public String deleteData(int id) {
		String msg = dao.deleteData(id);
		return msg;
	}

	public String updateData(Employee e, int id) {
		String msg = dao.updateData(e, id);
		return msg;
	}

	public List<Employee> getAllData() {
		List<Employee> list = dao.getAllData();
		return list;
	}

	public Employee getSingleData(int id) {
		Employee e1 = dao.getSingleRecord(id);
		return e1;
	}
}
