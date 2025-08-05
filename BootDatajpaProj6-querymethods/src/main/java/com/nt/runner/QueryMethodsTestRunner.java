package com.nt.runner;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.Service.IDoctorService;
import com.nt.entity.Doctor;

@Component
public class QueryMethodsTestRunner implements CommandLineRunner {

	@Autowired
private	IDoctorService service;
	
@Override
	public void run(String... args) throws Exception {
//		service.showDoctorsByIncomeRange(20000.0, 300000.0).forEach(System.out::println);
	
	//select entity query
	System.out.println("=========Entitiy query============");
	service.searchDoctorsBySpecialization("MD-Cardio","paediatrics" ).forEach(System.out::println);
	
	//select scalar projection for specific multiple col values
	System.out.println("=========Scalar projection multiple colum value============");
		service.showDoctorsByIncome(20000.0,200000.0).forEach(row->{
		System.out.println(Arrays.toString(row));		
				
});
		
		//select scalar projection for specific single col values
		System.out.println("=========Scalar projection single colum value============");
		service.showDoctorsByIncomeRange(20000.0,300000.0).forEach(System.out::println);

		System.out.println("===========single row entity query===");
		Doctor doctor=service.searchDoctorByDocName("Renu1");
		System.out.println("Doctorinfo: "+doctor);
}	

}
