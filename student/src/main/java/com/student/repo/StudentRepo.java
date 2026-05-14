package com.student.repo;

import com.student.entity.Student;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
@Scope("singleton")
public interface StudentRepo extends JpaRepository<Student, Integer>{
	@Query(value="select name from student  where id= :value",nativeQuery=true)
	String getName(@Param("value")int id);
	
	@Query(value="select email from student where id=:value",nativeQuery = true)
	public String getEmail(@Param("value")int id);
	
	@Query(value="select marks from student where id=:value",nativeQuery = true)
	public double getMarks(@Param("value")int id);
	
	@Query(value="select phn from student where id=:value",nativeQuery = true)
	public String getPhoneNumber(@Param("value")int id);
	
	@Query(value="select image from student where id=:value",nativeQuery = true)
	public byte[] getImage(@Param("value")int id);
	
	@Modifying
	@Transactional
	@Query(value="delete from student where id=:value",nativeQuery = true)
	public int deleteStudent(@Param("value")int id);
	
	
	@Query(value="select * from student",nativeQuery = true)
	public List<Student> getAllStudent();
	
	@Query(value="select * from student where id=:value",nativeQuery = true)
	public Student getStudent(@Param("value")int id);
	

}
