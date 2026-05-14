package com.student.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.student.entity.Student;
import com.student.exception.ExceptionHandler;
import com.student.repo.StudentRepo;
import com.student.serviceInterface.StudentServiceIntference;

@Service
@Scope("singleton")
public class StudentService implements StudentServiceIntference {
	
	@Autowired
	StudentRepo strep;

	@Override
	public String getName(int id) {
		String name=strep.getName(id);
		if(name==null) {
			throw new ExceptionHandler("this id is not in database");
			
		}
		return name;
	}

	@Override
	public String getEmail(int id) {
		
		String email=strep.getEmail(id);
		if(email==null) {
			throw new ExceptionHandler("data is not in database");
		}
		return email;
	}

	@Override
	public double getMarks(int id) {
		Student st=getStudent(id);
		if(st==null) {
			throw new ExceptionHandler("this object not in database");
		}
		return strep.getMarks(id);
		
	}

	@Override
	public String getPhoneNumber(int id) {
		String phn=strep.getPhoneNumber(id);
		if(phn==null) {
			throw new ExceptionHandler("this object not in database");
		}
		return phn;
	}

	@Override
	public byte[] getImage(int id) {
		byte[]image=strep.getImage(id);
		if(image==null) {
			throw new ExceptionHandler("this object not in database");
		}
		return image;
	}

	@Override
	public String deleteStudent(int id) {
		Student st=strep.getStudent(id);
		if(st==null) {
			throw new ExceptionHandler("this object not in database");
		}
		int indicate=strep.deleteStudent(id);
		if(indicate!=0) {
			return "deleted successfull";
		}
		return "not deleted successfull";
	}

	@Override
	public Student updateStudent(int id,Student st1) {
		Student st=getStudent(id);
		if(st==null) {
			throw new ExceptionHandler("this object not in database");
		}
		st.setCourse(st1.getCourse());
		st.setEmail(st1.getEmail());
		st.setImage(st1.getImage());
		st.setMarks(st1.getMarks());
		st.setName(st1.getName());
		st.setPhn(st1.getPhn());
		strep.save(st);
		return st1;
	}

	@Override
	public List<Student> getAllStudent() {
		List<Student>list=strep.getAllStudent();
		return list;
	}

	@Override
	public String setStudent(Student st) {
		strep.save(st);
		return "added sucessfull";
	}

	@Override
	public Student getStudent(int id) {
		Student st=strep.getStudent(id);
		if(st==null) {
			throw new ExceptionHandler("this data is not in database");
		}
		return st;
	}

	

}
