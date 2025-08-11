package com.employeeService.EmployeeService.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.employeeService.EmployeeService.Client.AddressClient;
import com.employeeService.EmployeeService.Entity.AddressResponse;
import com.employeeService.EmployeeService.Entity.Employee;
import com.employeeService.EmployeeService.Entity.EmployeeResponse;
import com.employeeService.EmployeeService.Repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository empRepo;

	@Autowired
	private ModelMapper model;
	
	@Autowired
	private AddressClient addressClient;
	
	public EmployeeResponse findByid(int id) {
		Optional<Employee> employee = empRepo.findById(id);
		EmployeeResponse employeeResponse = model.map(employee, EmployeeResponse.class);
		
		
		//FeignClient
		ResponseEntity<AddressResponse> addressResponse = addressClient.getAddressByEmployeeId(id);
		employeeResponse.setAddressResponse(addressResponse.getBody());
		return employeeResponse;
	}
	 
}
