package com.example.Students_Data.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Students_Data.Repository.StudentsRepository;
import com.example.Students_Data.StudentEntity.Students;
@Service
public class StudentsService { 
	@Autowired
	private StudentsRepository studr;

	public Students studentSave(Students stu) {
		
		return studr.save(stu);
	}
	
	public List<Students> getsudentRead() {
		return studr.findAll();
		
	}
	public String studentsdelete(int id) {
		studr.deleteById(id);
		return "delete students";
	}
	
	}

