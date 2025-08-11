package com.addressService.AddressService.Service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.addressService.AddressService.Entity.Address;
import com.addressService.AddressService.Entity.AddressResponse;
import com.addressService.AddressService.Repository.AddressRepository;

@Service
public class AddressService {
	
	@Autowired
	private AddressRepository addRepo;
	
	@Autowired
	private ModelMapper model;
	
	public AddressResponse findAddressByEmployeeId(int id) {
		Optional<Address> address = addRepo.findAddressByEmployeeId(id);
		AddressResponse addressResponse = model.map(address, AddressResponse.class);
		return addressResponse;
		
	}
}
