package com.demo.controller;
import com.demo.service.UserService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.entity.DonorInformation;
import com.demo.service.DonorService;

@Controller
public class DonorController 
{

   @Autowired
	DonorService donorService;

	
	@RequestMapping("/toDonorRegistrationPage")
	public String donorRegistrationPage()
	{
		return "DonorRegistrationPage";
	}
	
	@RequestMapping("/donorRegistration")
	public String donorRegistration(DonorInformation donorInformation)
	{
		donorService.donorRegistrationDataInsertSelect(donorInformation);//User Service Method
		
		// userService.allUserDetails();
		
		return "ThankYouPage";
	}
	
	@RequestMapping("/getAllDonor")
	public String getAllUserDetails(Model model)
	{
		List<DonorInformation> allDonorDetails=donorService.allDonorDetails();
		
		model.addAttribute("alldonorDetails", allDonorDetails);
		
		return "DisplayAllDonorDetailsPage";
	}
	
	@RequestMapping("/needBlood")
	public String needBlood()
	{
		return "redirect:/getAllDonor";
	}
	
//	@RequestMapping("/thankyouPage")
//	public String thanks()
//	{
//	 return "ThankYouPage";
//	}
	
	@RequestMapping("/getByAddress")
	public String getDonorByUsingAddress(@RequestParam("address") String donorAddress,Model model)
	{
		List<DonorInformation> listDonorDetailsByAddress=donorService.getDonorDetailsByUsingAddress(donorAddress);
		model.addAttribute("alldonorDetails", listDonorDetailsByAddress);
		
		return "DisplayAllDonorDetailsPage";
	}
	
	@RequestMapping("/getByBloodGroup")
	public String getDonorByUsingBloodGroup(@RequestParam("bloodgroup") String donorBloodgroup,Model model)
	{
		List<DonorInformation> listDonorDetailsByBloodGroup=donorService.getDonorDetailsByUsingBloodGroup(donorBloodgroup);
		model.addAttribute("alldonorDetails", listDonorDetailsByBloodGroup);
		
		return "DisplayAllDonorDetailsPage";
	}
	
	@RequestMapping("/sendMail")
	public String sendMail(@RequestParam("emailid") String toEmail) 
	{
	    donorService.sendEmailToDonor(toEmail);  // Controller calls service
	    return "ThankYouPage"; // After mail sent
	}
	
	
	
}
