package com.yatish.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yatish.model.EmployeeModel;

@Service
public interface EmployeeService {

	String addEmployee(EmployeeModel... employeeModel);

	EmployeeModel getEmployeeId(Integer id);

	List<EmployeeModel> getAllEmployees();

	List<EmployeeModel> getEmployeesByName(String name);

	List<EmployeeModel> getEmployeesByCity(String city);

	List<EmployeeModel> getEmployeesByRole(String role);

	EmployeeModel updateEmployee(Integer id, EmployeeModel model);

	void deleteEmployee(Integer id);

}
