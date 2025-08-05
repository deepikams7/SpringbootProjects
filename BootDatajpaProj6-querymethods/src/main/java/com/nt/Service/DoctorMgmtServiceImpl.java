package com.nt.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Doctor;
import com.nt.repository.IDoctorRepo;

@Service
public class DoctorMgmtServiceImpl implements IDoctorService {
	
	@Autowired
	private IDoctorRepo doctorRepo;


//	@Override
//	public List<Doctor> showDoctorsByIncomeRange(double startRange, double endRange) {
//		
//		return doctorRepo.searchDoctorsByIncomeRange(startRange, endRange);
//	}
	
	@Override
	public List<Doctor> searchDoctorsBySpecialization(String sp1, String sp2) {
		//use repo
		List<Doctor> list=doctorRepo.searchDoctorsBySpecialization(sp1, sp2);
		
		return list;
		}


@Override
public List<Object[]> showDoctorsByIncome(double start, double end) {
	List<Object[]> list=doctorRepo.searchDoctorsByIncome(start, end);
	return list;
}


@Override
public List<String> showDoctorsByIncomeRange(double min, double max) {
	List<String> list=doctorRepo.searchDoctorsByIncomeRange(min,max);
	return list;
	
}


@Override
public Doctor searchDoctorByDocName(String docName) {
	Doctor doc=doctorRepo.showDoctorinfoByName(docName).orElseThrow(()->new IllegalArgumentException("Doctor not found"));
	
	return doc;
}
		
		
			
	}


