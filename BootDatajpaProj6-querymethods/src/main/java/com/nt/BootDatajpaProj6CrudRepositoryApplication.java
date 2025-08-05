package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.Service.IDoctorService;
import com.nt.entity.Doctor;

@SpringBootApplication
public class BootDatajpaProj6CrudRepositoryApplication {

	public static void main(String[] args) {
		//get IOC container
	ApplicationContext ctx=	SpringApplication.run(BootDatajpaProj6CrudRepositoryApplication.class, args);
	
		
		
		
		
		
		//close the IOC container
		((ConfigurableApplicationContext)ctx).close();
	}

}
