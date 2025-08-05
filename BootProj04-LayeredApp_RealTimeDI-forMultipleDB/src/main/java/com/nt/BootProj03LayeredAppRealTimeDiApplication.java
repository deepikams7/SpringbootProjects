package com.nt;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ImportResource;

import com.nt.controller.PayrollOperationsController;
import com.nt.model.Employee;

@SpringBootApplication
@ImportResource("com/nt/cfgs/applicationContext.xml")
public class BootProj03LayeredAppRealTimeDiApplication {

	public static void main(String[] args) {
		
		//read the inputs from the enduser
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter employee name: ");
		String name=sc.next();
		System.out.println("Enter the employee desg: ");
		String desg=sc.next();
		System.out.println("Enter the employee basicsalary: ");
		double basicSalary=sc.nextDouble();
		
		
		//create the Employee class object
		Employee emp=new Employee();
		emp.setDesg(desg);
		emp.setEname(name);
		emp.setSalary(basicSalary);
		
		
		//get the IOC container
	ApplicationContext ctx=	SpringApplication.run(BootProj03LayeredAppRealTimeDiApplication.class, args);
	//get Controller class object
	PayrollOperationsController controller=ctx.getBean("payrollController",PayrollOperationsController.class);
	//invoke the b method
	
	try {
		String result=controller.processEmployee(emp);
				System.out.println(result);
	}//try
	catch(Exception e) {
		e.printStackTrace();
		System.out.println("Internal problem--Try again" +e.getMessage());
		
	}
	//close the container
	((ConfigurableApplicationContext)ctx).close();
	
	}

}
