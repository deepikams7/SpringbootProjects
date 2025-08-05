package com.nt.repository;

import org.springframework.data.repository.CrudRepository;

import com.nt.entity.Doctor;
//T is mapped with entity class type and ID is mapped with id prop type

public interface IDoctorRepo extends CrudRepository<Doctor, Integer> {

	
	
	
}
