package com.codingshuttle.youtube.hospitalManegment;

import Hosipatal.Event.Repository.PatientRepository;
import StudenmanagementSystem.Entity.Student;
import StudenmanagementSystem.Repository.studentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import Hosipatal.Event.Patient;
import java.util.List;

@SpringBootTest
class HospitalManegmentApplicationTests {
    @Autowired
	private PatientRepository patientRepository;
	@Test
	void print(){
		List<Patient> paitent= patientRepository.findAll();
		System.out.println(paitent);
	}
	@Autowired
	private studentRepository studentRepository;
	@Test
	void hii(){
		List<Student> s=studentRepository.findAll();
	}


}
