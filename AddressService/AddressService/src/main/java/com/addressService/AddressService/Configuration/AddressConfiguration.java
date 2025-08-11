package com.addressService.AddressService.Configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AddressConfiguration {
	
	@Bean
	public ModelMapper model() {
		return new ModelMapper();
	}
}
