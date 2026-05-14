package com.student.exception;



//@RestControllerAdvice //this is for global exception handler
public class ExceptionHandler extends RuntimeException{
	
	//@org.springframework.web.bind.annotation.ExceptionHandler(class name.class) when you use this global exception
	public ExceptionHandler(String msg){
		super(msg);
		
	}
	
	

}
