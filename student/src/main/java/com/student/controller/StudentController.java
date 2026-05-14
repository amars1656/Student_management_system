package com.student.controller;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.entity.Student;
import com.student.service.StudentService;



@RestController
@RequestMapping("/stcnt")
@Scope("singleton")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
	
	@Autowired
	StudentService stser;
	
	@GetMapping("{id}/name")
	public String getName(@PathVariable("id")int id) {
		String name=stser.getName(id);
		return name;
		
	}
	
	@GetMapping("{id}/email")
	public String getEmail(@PathVariable("id")int id){
		String email= stser.getEmail(id);
		return email;
	}
	@GetMapping("{id}/marks")
	public double getMarks(@PathVariable("id")int id) {
		return stser.getMarks(id);
	}
	@GetMapping("{id}/phn")
	public String getPhoneNumber(@PathVariable("id")int id) {
		return stser.getPhoneNumber(id);
		
	}
	@GetMapping("{id}/image" )
	public byte[] getImage(@PathVariable("id")int id){
		byte[]arr=stser.getImage(id);
		try {
		FileOutputStream file=new FileOutputStream("image.jpg");
		file.write(arr);
		file.close();
		return stser.getImage(id);
		}
		catch(FileNotFoundException ex) {
			ex.getMessage();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}
	
	@DeleteMapping("{id}/delete")
	public String deleteStudent(@PathVariable("id")int id) {
		return stser.deleteStudent(id);
		
	}
	
	@PutMapping("{id}/object")
	public Student updateStudent(@PathVariable("id")int id,@RequestBody Student st) {
		return stser.updateStudent(id, st);
	}
	
	@GetMapping("/getAll")
	public List<Student> getAllStudent(){
		return stser.getAllStudent();
	}
	
	@PostMapping("/set")
	public String setStudent(@RequestBody Student st) {
		return stser.setStudent(st);
		
	}
	
	@GetMapping("{id}/getstudent")
	public Student getStudent(@PathVariable("id")int id) {
		return stser.getStudent(id);
		
	}

}
