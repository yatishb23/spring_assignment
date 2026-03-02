package com.yatish.rest.api;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.yatish.model.EmployeeModel;
import com.yatish.service.EmployeeService;

@RestController
@RequestMapping("api/emp")
public class EmployeeApi {
	private static final Logger log = LoggerFactory.getLogger(EmployeeApi.class);

	@Autowired
	private EmployeeService service;

	@PostMapping
	public ResponseEntity<String> addEmployee(@RequestBody EmployeeModel... list) {
		String res = service.addEmployee(list);
		return ResponseEntity.status(HttpStatus.CREATED).body(res);
	}

	@GetMapping("/{id}")
	public EmployeeModel getEmployeeById(@PathVariable Integer id) {
		return service.getEmployeeId(id);
	}

	@GetMapping
	public List<EmployeeModel> getAllEmployees() {
		return service.getAllEmployees();
	}

	@GetMapping("/name")
	public List<EmployeeModel> getEmployeesByName(@RequestParam String name) {
		return service.getEmployeesByName(name);
	}

	@GetMapping("/city")
	public List<EmployeeModel> getEmployeesByCity(@RequestParam String city) {
		return service.getEmployeesByCity(city);
	}

	@GetMapping("/role")
	public List<EmployeeModel> getEmployeesByRole(@RequestParam String role) {
		return service.getEmployeesByRole(role);
	}

	@PutMapping("/{id}")
	public EmployeeModel updateEmployee(@PathVariable Integer id, @RequestBody EmployeeModel model) {
		return service.updateEmployee(id, model);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {
		service.deleteEmployee(id);
		return ResponseEntity.ok("Employee deleted successfully");
	}

}
