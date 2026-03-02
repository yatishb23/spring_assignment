package com.yatish.service;

import java.util.Arrays;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yatish.dao.EmployeeDAO;
import com.yatish.entity.EmployeeEntity;
import com.yatish.model.EmployeeModel;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeDAO dao;

	@Autowired
	private ModelMapper modelMapper;

	@Override
	public String addEmployee(EmployeeModel... employeeModel) {

		List<EmployeeEntity> entityList = Arrays.stream(employeeModel)
				.map(model -> modelMapper.map(model, EmployeeEntity.class)).toList();
		return dao.addEmployee(entityList);
	}

	@Override
	public EmployeeModel getEmployeeId(Integer id) {
		EmployeeEntity emp = dao.getEmployeeById(id);
		EmployeeModel empModel = modelMapper.map(emp, EmployeeModel.class);
		return empModel;
	}

	@Override
	public List<EmployeeModel> getAllEmployees() {
		List<EmployeeModel> list = dao.getAllEmployees().stream().map(e -> modelMapper.map(e, EmployeeModel.class))
				.toList();
		return list;
	}

	@Override
	public List<EmployeeModel> getEmployeesByName(String name) {
		return dao.getEmployeesByName(name).stream().map(e -> modelMapper.map(e, EmployeeModel.class)).toList();
	}

	@Override
	public List<EmployeeModel> getEmployeesByCity(String city) {
		return dao.getEmployeesByCity(city).stream().map(e -> modelMapper.map(e, EmployeeModel.class)).toList();
	}

	@Override
	public List<EmployeeModel> getEmployeesByRole(String role) {
		return dao.getEmployeesByRole(role).stream().map(e -> modelMapper.map(e, EmployeeModel.class)).toList();
	}

	@Override
	public EmployeeModel updateEmployee(Integer id, EmployeeModel model) {
		EmployeeEntity entity = modelMapper.map(model, EmployeeEntity.class);
		EmployeeEntity updated = dao.updateEmployee(id, entity);
		return modelMapper.map(updated, EmployeeModel.class);
	}

	@Override
	public void deleteEmployee(Integer id) {
		dao.deleteEmployee(id);
	}
}
