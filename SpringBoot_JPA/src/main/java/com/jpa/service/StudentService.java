package com.jpa.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jpa.dao.StudentDao;
import com.jpa.entity.StudentEntity;

@Service
public class StudentService {

	@Autowired
	StudentDao d;

	public String insertData(StudentEntity s) {

		d.save(s);
		return "Data inserted successfully...";

	}

	public String deletData(int id) {

		d.deleteById(id);
		return "Data deleted successfully...";

	}

	public String updateData(StudentEntity s , int id) {

		StudentEntity s1 = d.getById(id);
		
		s1.setName(s.getName());
		s1.setEmail(s.getEmail());
		s1.setCourse(s.getCourse());
		s1.setId(s.getId());
		
		d.save(s1);
		return "Data updated successfully...";

	}

	public StudentEntity getsingleData(int id) {

	StudentEntity s1 = d.getById(id);
		
		return s1;

	}

	public List<StudentEntity> getallData() {

		 return d.findAll();

	}


}
