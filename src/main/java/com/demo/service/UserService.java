package com.demo.service;

import java.util.List;
import java.util.Optional;

import com.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.DAO.UserDAO;
import com.demo.FirstSpringBootProjectApplication;
import com.demo.entity.UserInformation;
import com.demo.exception.UserException;

//This class Used to Validating..
@Service
public class UserService 
{

    private final FirstSpringBootProjectApplication firstSpringBootProjectApplication;

    private final UserRepository userRepository;
	@Autowired
	UserDAO userDAO;

    UserService(UserRepository userRepository, FirstSpringBootProjectApplication firstSpringBootProjectApplication) {
        this.userRepository = userRepository;
        this.firstSpringBootProjectApplication = firstSpringBootProjectApplication;
    }
	
	public UserInformation userRegisrationData(UserInformation userInformation)
	{
			List<UserInformation> listUserDetails=userDAO.selectAllUserDetails();
			
			UserInformation user=new UserInformation();
			//---------------------GMailId Number--------------------
			int count=0;			
			for (UserInformation userInformation2 : listUserDetails) 
			{
				if(userInformation2.getUseremailid().equals(userInformation.getUseremailid()))
				{
					count++;
				}
			}
			if(count>0)
			{
				throw new UserException("EmailId Already Exits..");
			}
			else
			{
				user.setUseremailid(userInformation.getUseremailid());
			}
	//---------------------Mobile Number--------------------
			int mbCount=0;
			for (UserInformation userInformation2 : listUserDetails) 
			{
				if(userInformation2.getUsermobilenumber()==(userInformation.getUsermobilenumber()))
				{
					mbCount++;
				}
			}
			if(mbCount>0)
			{
				throw new UserException("Mobile Number Already Exits..");
			}
			else
			{
				user.setUsermobilenumber(userInformation.getUsermobilenumber());
			}
			
			//---------------------Password Number--------------------
			int passwordCount=0;
			for (UserInformation userInformation2 : listUserDetails) 
			{
				if(userInformation2.getUserpassword().equals(userInformation.getUserpassword()))
				{
					passwordCount++;
				}
			}
			if(passwordCount>0)
			{
				throw new UserException("Password Already Exits..");
			}
			else
			{
				user.setUserpassword(userInformation.getUserpassword());
			}
			user.setUsername(userInformation.getUsername());
			user.setAddress(userInformation.getAddress());
			user.setGender(userInformation.getGender());
			
			return userDAO.insertUserInformationDetails(user);//TO Insert Object	
	}
	
	public List<UserInformation> allUserDetails()
	{
		return userDAO.selectAllUserDetails();
	}
	
	public List<UserInformation> getUserDetailsByUsingUserName(String name)
	{
		return userDAO.selectUserByUserName(name);
	}
	
	public List<UserInformation> findUserDetailsByUsingUserGender(String userGender)
	{
		return userDAO.selectUserByUserGender(userGender);
	}
	
	public List<UserInformation> readUserByUsingNameOrGenderOrEmailIdOrPasswordOrAddress(String filteruser)
	{
		return userDAO.selectUserByUsingNameOrGenderOrEmailIdOrPasswordOrAddress(filteruser);
	}
	
	public boolean deleteUserByUserEmaild(String emailId)
	{
		return userDAO.deleteUserByUserEmailId(emailId);
	}

	

	public UserInformation updateUserByUserDetails(UserInformation userInformation)
	{
		return userDAO.upadteUserByUsingUserDetails(userInformation);
		
	}
	
	public boolean userLoginDetails(String emailId,String password)
	{
		UserInformation userInformation= userDAO.userLoginEqualsEmailIdPassword(emailId);
		try 
		{
			if(userInformation.getUserpassword().equals(password))
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (UserException e) 
		{
			// TODO: handle exception
			e.getExceptionmsg();
			return false;
		}
		
	}
	
	public UserInformation getUserByEmail(String emailid)
	{
		return userDAO.getUserByEmail(emailid);
	}
}
