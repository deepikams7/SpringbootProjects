//DAOInterface

package com.nt.dao;

import com.nt.model.Employee;

public interface IEmployeeDAO {
	//we are rethrowing the exception i.e exception propagation
	
	public int insert(Employee emp)throws Exception;

}
