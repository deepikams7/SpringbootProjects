package com.nt.Service;

import java.util.List;


import com.nt.entity.Doctor;

public interface IDoctorService {
	
//public List<Doctor> showDoctorsByIncomeRange(double startRange,double endRange);
public List<Doctor> searchDoctorsBySpecialization(String sp1,String sp2);
public List<Object[]> showDoctorsByIncome(double start, double end);
public List<String> showDoctorsByIncomeRange(double min, double max);

public Doctor searchDoctorByDocName(String docName);
}
