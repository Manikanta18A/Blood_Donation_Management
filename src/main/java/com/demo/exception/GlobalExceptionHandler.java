package com.demo.exception;

import com.demo.controller.TestController;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler 
{
//	@ResponseBody
	@ExceptionHandler(UserException.class)
	public String userRelatedException(UserException userException,Model model)
	{
		System.err.println("User Related Exception");
		String exceptionmsg=userException.getExceptionmsg();
		model.addAttribute("exceptionmsg", exceptionmsg);
		return "UserRegistration";
	}
}
