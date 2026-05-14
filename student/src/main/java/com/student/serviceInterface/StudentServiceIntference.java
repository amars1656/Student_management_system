package com.student.serviceInterface;

import java.util.List;

import com.student.entity.Student;

public interface StudentServiceIntference {
	public String getName(int id);
	public String getEmail(int id);
	public double getMarks(int id);
	public String getPhoneNumber(int id);
	public byte[] getImage(int id);
	
	public String deleteStudent(int id);
	
	public Student updateStudent(int id,Student st);
	
	public List<Student> getAllStudent();
	
	public String setStudent(Student st);
	
	public Student getStudent(int id);
}
