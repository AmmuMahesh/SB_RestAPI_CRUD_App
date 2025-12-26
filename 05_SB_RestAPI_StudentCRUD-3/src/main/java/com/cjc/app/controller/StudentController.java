package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.Student;
import com.cjc.app.model.Students;
import com.cjc.app.service.StudentService;

@RestController
@RequestMapping(value = "/api")
public class StudentController 
{	
	@Autowired
	private StudentService studentService;
	
// POST http://localhost:9000/api/addStudent	
	@PostMapping(value = "/addStudent",
			consumes = {"application/json","application/xml"},
			produces = {"application/json","application/xml"})
	public Student addStudent(@RequestBody Student student) 
	{
		Student dbstudent = studentService.addStudent(student);
		return dbstudent;
	}
	
// GET http://localhost:9000/api/getStudent/1	
	@GetMapping(value = "/getStudent/{sid}",
			produces = {"application/json","application/xml"},
			consumes = {"application/json","application/xml"}
			)
	public Student getStudent(@PathVariable ("sid") int sid) 
	{
		Student dbstudent = studentService.getStudent(sid);
		return dbstudent;
	}

	//GET http://localhost:9000/api/getAllStudents
	@GetMapping(value = "/getAllStudents")
	public List<Student> getAllStudents()
	{
		List<Student> dbstulist = studentService.getAllStudents();
		return dbstulist;
	} 
	
//GET http://localhost:9000/api/getAllStudentsXml	
	@GetMapping(value = "/getAllStudentsXml")
	public Students getAllStudentsxml() 
	{
		List<Student> dbstudents = studentService.getAllStudents();
		Students students = new Students();
		students.setStulist(dbstudents);
		 List<Student> list = students.getStulist();
		 return students;
	}
	
}