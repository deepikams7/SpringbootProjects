//SeasonFinder.java(target class)

package com.nt.sbeans;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {
	//bean property
	@Autowired
	private LocalDate ldt;
	
	
	//business method
	public String findSeason()
	{
		//get current month
		int month= ldt.getMonthValue();
		
		//show season name
		if(month>=3 && month<=6)
			return "Summer season";
		else if(month>=7 && month<=10)
		return "rainy season";
		else
			return "winter Season";
	}
		
		
		
		
	}
	
	


