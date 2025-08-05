//MAIN CLASS CUM CONFIGURATION CLASS

package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.SeasonFinder;

@SpringBootApplication
public class BootProj01DependencyInjectionApplication {


	//predefined class local date is becoming spreing bean because of this @bean method
	@Bean(name="ld")
	public LocalDate createDate() {
		return LocalDate.now();
		
	}

	public static void main(String[] args) {
		
		//get IOC container from the run() method
		//we are not creating the container ,just getting access to the container
		//run method take the current classi.e BootProj01DependencyInjectionApplication.class as CONFIGURATION CLASS
		ApplicationContext ctx=SpringApplication.run(BootProj01DependencyInjectionApplication.class, args);
		
		//get the spring bean class object
		SeasonFinder finder = ctx.getBean("sf",SeasonFinder.class);
		
		//invoke the business method
		String seasonName=finder.findSeason();
		System.out.println("SeasonName:: " +seasonName );
		
		
		//close the ioc container - type casting is reqd
		((ConfigurableApplicationContext)ctx).close();
		
		
		
		
		
		
		
	}
	
	

}
