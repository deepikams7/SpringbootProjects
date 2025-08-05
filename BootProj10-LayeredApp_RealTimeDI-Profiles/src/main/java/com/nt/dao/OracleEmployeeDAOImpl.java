//OracleEmployeeDAOImpl.java

package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.nt.model.Employee;

//empDAO is bean id it later becomes object name .generally short form of class name becomes bean id
@Repository("empDAO-oracle")
@Profile({"uat","prod"})
public class OracleEmployeeDAOImpl implements IEmployeeDAO {
	
	private static final String INSERT_EMPLOYEE_QUERY="INSERT INTO EMPLOYEE_INFO VALUES(EID_SEQ1.NEXTVAL,?,?,?,?,?)";
	
	@Autowired
	private DataSource ds;
	
	

	public OracleEmployeeDAOImpl() {
		System.out.println("OracleEmployeeDAOImpl: 0 param construcotr");
		
	}



	@Override
	public int insert(Employee emp) throws Exception {
		int count=0;
		try{
			//get pooled jdbc connection object
			Connection con=ds.getConnection();
			//create preparedstatement obj having pre-compiled query
			PreparedStatement ps=con.prepareStatement(INSERT_EMPLOYEE_QUERY);
			
			System.out.println(" injected DS obect class name : "+ds.getClass());
			
			//set values to query params
			ps.setString(1,emp.getEname());
			ps.setString(2, emp.getDesg());
			ps.setDouble(3,emp.getSalary());
			ps.setDouble(4, emp.getGrossSalary());
			ps.setDouble(5, emp.getNetSalary());
			
			//execute the query
			count=ps.executeUpdate();
		
	
		
	}//try
		
		catch(SQLException se)
		{
			se.printStackTrace();
			throw se;//exception rethrowing
			}
		
		
		//to handle all unknown exception
		catch(Exception e)
		{
			e.printStackTrace();
			throw e;//exception rethrowing
			}
		
		return count;
		}//method
}