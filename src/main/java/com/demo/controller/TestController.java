package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demo.entity.UserInformation;
import com.demo.repository.UserRepository;
import com.demo.service.UserService;

@Controller
public class TestController
{

    private final UserRepository userRepository;
	@Autowired
	UserService userService;

    TestController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
	
	@RequestMapping("/registrationPage")
	public String registrationPage()
	{
		return "UserRegistration";
	}
	
//	@ResponseBody
	@RequestMapping("/registration")
	public String userRegistration(UserInformation userInformation)
	{
		userService.userRegisrationData(userInformation);//User Service Method
		
		// userService.allUserDetails();
		
		return "redirect:/getAllUser";
	}
	
	@RequestMapping("/getAllUser")
	public String getAllUserDetails(Model model)
	{
		List<UserInformation> allUserDetails=userService.allUserDetails();
		
		model.addAttribute("alluserDetails", allUserDetails);
		
		return "DisplayAllUserDetails";
	}
	
//	@ResponseBody
	@RequestMapping("/getByName")
	public String getUserByUsingUserName(@RequestParam("username") String name,Model model)
	{
		
		List<UserInformation> listUserDetails=userService.getUserDetailsByUsingUserName(name);
		model.addAttribute("alluserDetails", listUserDetails);
		
		return "DisplayAllUserDetails";
	}
	
	@RequestMapping("/getByGender")
	public String findUserByUsingUserGender(@RequestParam("gender") String userGender,Model model)
	{
		List<UserInformation> listUserDetailsByGender=userService.findUserDetailsByUsingUserGender(userGender);
		model.addAttribute("alluserDetails", listUserDetailsByGender);
		
		return "DisplayAllUserDetails";
	}
	
//	@ResponseBody
	@RequestMapping("/filteruser")
	public String filterUserDetails(@RequestParam("usernameorgenderoruseremailidoruserpasswordoraddress")String filteruser,Model model)
	{
		List<UserInformation> listUserDetails=userService.readUserByUsingNameOrGenderOrEmailIdOrPasswordOrAddress(filteruser);
				
			model.addAttribute("alluserDetails", listUserDetails);
			return "DisplayAllUserDetails";
	}
	
	//Based On Primary Key
	@RequestMapping("/deleteUser")
	public String deleteUserByUsingEmailId(@RequestParam("useremailid")String emailId)
	{
		if(userService.deleteUserByUserEmaild(emailId))
		{
			return "redirect:/getAllUser";
		}
		else
		{
			return "redirect:/getAllUser";
		}
	}
	
	@RequestMapping("/userUpdate")
	public String update(@RequestParam("useremailid") String emailId, Model model)
	{
		 List<UserInformation> list = userService.allUserDetails();
		    for (UserInformation info : list) 
		    {
		        if (info.getUseremailid().equals(emailId)) 
		        {
		            model.addAttribute("userinfo", info);
		            break;
		        }
		    }
		    return "UserUpdate";

	}
	
	@RequestMapping("/updateuser")
	public String updatePage(UserInformation userInformation)
	{
		userService.updateUserByUserDetails(userInformation);
		return "redirect:/getAllUser";
	}
	
	@RequestMapping("/userLoginPage")
	public String userLoginPage()
	{
		return "UserLogin";
	}
	
	@RequestMapping("/userLogin")
	public String userLoginNextPage(@RequestParam("useremailid") String emailId,@RequestParam("userpassword")String password,Model model)
	{
		
		if(userService.userLoginDetails(emailId, password))
		{
			UserInformation loggedInUser =userService.getUserByEmail(emailId);
			model.addAttribute("loggedInUser", loggedInUser);
			return "Donoer";
		}
		else
		{
			return "redirect:/userLoginPage";
		}
	}
	
	@RequestMapping("/readyToDonate")
		public String fetchUserDetailsForDonation(@RequestParam("emailid") String emailid,Model model)
		{
			UserInformation user=userService.getUserByEmail(emailid);
			model.addAttribute("userDetails", user);
			return "DonorRegistrationPage";
		}
}
