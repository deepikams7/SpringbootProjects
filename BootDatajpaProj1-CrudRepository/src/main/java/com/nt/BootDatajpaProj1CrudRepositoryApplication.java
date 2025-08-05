package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.Service.IDoctorService;
import com.nt.entity.Doctor;

@SpringBootApplication
public class BootDatajpaProj1CrudRepositoryApplication {

	public static void main(String[] args) {
		//get IOC container
	ApplicationContext ctx=	SpringApplication.run(BootDatajpaProj1CrudRepositoryApplication.class, args);
	
		//get service class obj
		IDoctorService service=ctx.getBean("doctorService",IDoctorService.class);
		
		try {
			//create Doctor class object
			Doctor doctor=new Doctor();
			doctor.setDocName("arun");
			doctor.setSpecialization("paediatrics");
			doctor.setIncome(250000.0);
			
			//invoke the business method
			String resultMsg=service.registerDoctor(doctor);
			System.out.println(resultMsg);
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		//close the IOC container
		((ConfigurableApplicationContext)ctx).close();
	}

}
