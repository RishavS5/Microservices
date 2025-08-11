package com.addressService.AddressService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.addressService.AddressService.Entity.AddressResponse;
import com.addressService.AddressService.Service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressController {
	
	@Autowired
	private AddressService addressService;
	
	@GetMapping("/getAddressByid/{id}")
	public AddressResponse getAddressByEmployeeId(@PathVariable int id) {
		return addressService.findAddressByEmployeeId(id);
	}
}
