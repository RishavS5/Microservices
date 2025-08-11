package com.employeeService.EmployeeService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employeeService.EmployeeService.Entity.EmployeeResponse;
import com.employeeService.EmployeeService.Service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<EmployeeResponse> findByid(@PathVariable int id) {
		EmployeeResponse employeeResponse = employeeService.findByid(id);
		return new ResponseEntity<EmployeeResponse>(employeeResponse, HttpStatus.OK);
	}
}
