package com.yatish.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.yatish.entity.EmployeeEntity;
import com.yatish.repo.EmployeeRepo;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {
	@Autowired
	private EmployeeRepo repo;

	@Override
	public String addEmployee(List<EmployeeEntity> list) {
		repo.saveAll(list);
		return "Welcome";
	}

	@Override
	public EmployeeEntity getEmployeeById(Integer id) {
		Optional<EmployeeEntity> emp = repo.findById(id);
		return emp.get();
	}

	@Override
	public List<EmployeeEntity> getEmployeeByNameAndCity(String name, String city) {
		return repo.findByNameAndCity(name, city);
	}

	@Override
	public List<EmployeeEntity> getAllEmployees() {
		return repo.findAll();
	}

	@Override
	public List<EmployeeEntity> getEmployeesByName(String name) {
		return repo.findByName(name);
	}

	@Override
	public List<EmployeeEntity> getEmployeesByCity(String city) {
		return repo.findByCity(city);
	}

	@Override
	public List<EmployeeEntity> getEmployeesByRole(String role) {
		return repo.findByRole(role);
	}

	@Override
	public EmployeeEntity updateEmployee(Integer id, EmployeeEntity employee) {
		EmployeeEntity existing = repo.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));

		existing.setName(employee.getName());
		existing.setCity(employee.getCity());
		existing.setRole(employee.getRole());
		return repo.save(existing);
	}

	@Override
	public void deleteEmployee(Integer id) {
		repo.deleteById(id);
	}

	@Override
	public List<EmployeeEntity> getEmployeeByEmp_NameAndEmp_City(String emp_name, String emp_city) {
		return null;
	}
}
