package com.yatish.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yatish.entity.EmployeeEntity;

public interface EmployeeRepo extends JpaRepository<EmployeeEntity, Integer> {

	List<EmployeeEntity> findByNameAndCity(String name, String city);

	List<EmployeeEntity> findByName(String name);

	List<EmployeeEntity> findByCity(String city);

	List<EmployeeEntity> findByRole(String role);
}
