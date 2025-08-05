//Employee.java

package com.nt.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter; 
@Getter
@Setter
@Data // for lombok api
public class Employee {
	
	private Integer eno;
	private String ename;
	private String desg;
	private Double salary;
	private Double grossSalary;
	private Double netSalary;
	//generate getters and setters method
		public Integer getEno() {
			return eno;
		}
		
		public void setEno(Integer eno) {
			this.eno = eno;
		}
		public String getEname() {
			return ename;
		}
		public void setEname(String ename) {
			this.ename = ename;
		}
		public String getDesg() {
			return desg;
		}
		public void setDesg(String desg) {
			this.desg = desg;
		}
		public Double getSalary() {
			return salary;
		}
		public void setSalary(Double salary) {
			this.salary = salary;
		}
		public Double getGrossSalary() {
			return grossSalary;
		}
		public void setGrossSalary(Double grossSalary) {
			this.grossSalary = grossSalary;
		}
		public Double getNetSalary() {
			return netSalary;
		}
		public void setNetSalary(Double netSalary) {
			this.netSalary = netSalary;
		}
		
		
	
	//setters && getters  (not required if ur using lombok api)
		 //  process :: select the properties -->right click -->source -->generate setters& getters
		 //  alt+shift+s , r  (shortcut key)



}
