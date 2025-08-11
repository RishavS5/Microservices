package com.addressService.AddressService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.addressService.AddressService.Entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{
	
	@Query(nativeQuery = true, value = "SELECT a.id, a.state FROM testdb.address a join test.employee e on e.id = a.employeeid")
	public Optional<Address> findAddressByEmployeeId(@Param("employeeid") int id);
}
