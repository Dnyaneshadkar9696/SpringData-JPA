package com.jpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.entity.StudentEntity;
import com.jpa.service.StudentService;

@RestController
public class StudentController {

	@Autowired
	StudentService sd;

	@PostMapping("/register")
	public String insertData(StudentEntity s) {

		String sdm = sd.insertData(s);

		return sdm;
	}

	@DeleteMapping("/delete/{id}")
	public String deleteData(int id) {

		String sdm = sd.deletData(id);

		return sdm;
	}

	@PutMapping("/update/{id}")
	public String updateData(@RequestBody StudentEntity s ,@PathVariable int id) {

		String sdm = sd.updateData(s, id);

		return sdm;
	}

	@GetMapping("/get/{id}")
	public StudentEntity getsingleData(@PathVariable int id) {

		StudentEntity sdm = sd.getsingleData(id);

		return sdm;
	}

	@GetMapping("/getall")
	public List<StudentEntity> getallData() {

		List<StudentEntity> sdm = sd.getallData();

		return sdm;
	}

}
