//EmployeeMgmtServiceImpl.java  business logic

package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.nt.dao.IEmployeeDAO;
import com.nt.model.Employee;

@Service("empService")
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {

	@Autowired

	private IEmployeeDAO empDAO;
	
	
	
	public EmployeeMgmtServiceImpl() {
		System.out.println("EmployeeMgmtServiceImpl:0 param constructor()");
		
	}



	//throws will take care of exception propagation
	@Override
	public String registerEmployee(Employee emp) throws Exception {
		//calculate the gross salary and net salary
		double grossSalary= emp.getSalary()+(emp.getSalary()*0.4f);
	   double netSalary= grossSalary-(grossSalary*0.2f);
				
				//set gross salary,netsalary to Employee class object
	   emp.setGrossSalary(grossSalary);
	   emp.setNetSalary(netSalary);
	   
	   //use DAO
	   int count=empDAO.insert(emp);
	   //ternary operator like if condition
		return count==0?"Employee registration failed":"Employee registered and the salary== "+emp.getSalary()+"-- grossSalary == "+emp.getGrossSalary()+"-- netSalary== "+emp.getNetSalary();  
	}

}
