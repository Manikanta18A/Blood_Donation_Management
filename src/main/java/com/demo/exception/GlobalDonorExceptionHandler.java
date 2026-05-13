package com.demo.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalDonorExceptionHandler
{
	@ExceptionHandler(DonorException.class)
	public String donorRelatedException(DonorException donorException,Model model)
	{
		System.err.println("Donor Related Exception");
		String exceptionmsg=donorException.getExceptionmsg();
		model.addAttribute("exceptionmsg", exceptionmsg);
		return "DonorRegistrationPage";
	}
}
