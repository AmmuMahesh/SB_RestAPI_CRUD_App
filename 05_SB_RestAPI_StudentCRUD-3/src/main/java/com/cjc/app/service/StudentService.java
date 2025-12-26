package com.cjc.app.service;

import java.util.List;

import com.cjc.app.model.Student;

public interface StudentService {

	Student addStudent(Student student);

	Student getStudent(int sid);

	List<Student> getAllStudents();

}
