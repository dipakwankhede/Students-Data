package com.example.Students_Data.StudentController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Students_Data.Service.StudentsService;
import com.example.Students_Data.StudentEntity.Students;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StudentControlle {

  @Autowired
	private StudentsService  studService;
  
  
  @PostMapping
	public  Students studentSave(@RequestBody Students stu) {
		return studService.studentSave(stu);
		
	}
  	@GetMapping
  	public List<Students> studentread(){
		return studService.getsudentRead();
  	
  	}
  	@DeleteMapping("/delete/{id}")
  	public String studentsdelete(@PathVariable int id) {
  		return studService.studentsdelete(id);
  	}
}
