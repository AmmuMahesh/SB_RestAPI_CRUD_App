package com.cjc.app.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.model.Student;
import com.cjc.app.repository.StudentRepository;
import com.cjc.app.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student addStudent(Student student) {
		Student dbstudent = studentRepository.save(student);
		return dbstudent;
	}

	@Override
	public Student getStudent(int sid) {
		Student dbstudent = studentRepository.findById(sid).get();
		return dbstudent;
	}

	@Override
	public List<Student> getAllStudents() {
		List<Student> dbstulist = studentRepository.findAll();
		return dbstulist;
	}

}
