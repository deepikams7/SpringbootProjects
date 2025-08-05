package com.nt.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nt.entity.Doctor;
//T is mapped with entity class type and ID is mapped with id prop type

public interface IDoctorRepo extends JpaRepository<Doctor, Integer> {

//	@Query("FROM Doctor WHERE income>=?1 AND income<=?2")
//	public List<Doctor> searchDoctorsByIncomeRange(double startRange, double endRange);
//	
//	
//	@Query("FROM Doctor WHERE income>=:start AND income<=:end")
//	public List<Doctor> searchDoctorsByIncomeRange(double start, double end);
////	For entity query
	@Query("FROM Doctor WHERE specialization IN(:sp1,:sp2)ORDER BY specialization")
	public List<Doctor> searchDoctorsBySpecialization(String sp1,String sp2);
	
	//For scalar projection query-multiple specfic col values
	@Query("SELECT docId,docName,income FROM Doctor WHERE income BETWEEN :start and :end")
	public List<Object[]> searchDoctorsByIncome(double start,double end);
	
	//For sclar projection for single specific col values
	@Query("SELECT docName FROM Doctor WHERE income BETWEEN :min AND :max ")
	public List<String> searchDoctorsByIncomeRange(double min,double max);
	
	//===Entity query single record
	@Query("FROM Doctor where docName=:name")//assuming doc name as unique name
	public Optional<Doctor> showDoctorinfoByName(String name);
}
