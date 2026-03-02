package com.yatish.dao;

import java.util.List;

import com.yatish.entity.EmployeeEntity;

public interface EmployeeDAO {

	String addEmployee(List<EmployeeEntity> list);

	EmployeeEntity getEmployeeById(Integer id);

	List<EmployeeEntity> getEmployeeByNameAndCity(String name, String city);

	List<EmployeeEntity> getEmployeeByEmp_NameAndEmp_City(String emp_name, String emp_city);

	List<EmployeeEntity> getAllEmployees();

	List<EmployeeEntity> getEmployeesByName(String name);

	List<EmployeeEntity> getEmployeesByCity(String city);

	List<EmployeeEntity> getEmployeesByRole(String role);

	EmployeeEntity updateEmployee(Integer id, EmployeeEntity employee);

	void deleteEmployee(Integer id);
}
