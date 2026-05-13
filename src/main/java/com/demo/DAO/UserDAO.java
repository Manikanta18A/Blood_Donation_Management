    package com.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.demo.FirstSpringBootProjectApplication;
import com.demo.entity.UserInformation;
import com.demo.exception.UserException;
import com.demo.repository.UserRepository;

@Repository
/* It is used to specify the class is depending upon repository which is used to give the methods to perform database operations
 * it is also used to create the been of the user defined method 
 * It is the combination of @Component annotation
 */
public class UserDAO 
{

    private final FirstSpringBootProjectApplication firstSpringBootProjectApplication;
	@Autowired
	UserRepository userRepository;

    UserDAO(FirstSpringBootProjectApplication firstSpringBootProjectApplication) {
        this.firstSpringBootProjectApplication = firstSpringBootProjectApplication;
    }
	
	public UserInformation insertUserInformationDetails(UserInformation userInformation)
	{
		return userRepository.save(userInformation);
	}
	
	public List<UserInformation> selectAllUserDetails()
	{
		return userRepository.findAll();
	}
	
	public List<UserInformation> selectUserByUserName(String name)
	{
		return userRepository.getByUsername(name);
	}
	
	public List<UserInformation> selectUserByUserGender(String userGender)
	{
		return userRepository.findByGender(userGender);
	}
	
	public List<UserInformation> selectUserByUsingNameOrGenderOrEmailIdOrPasswordOrAddress(String filteruser)
	{
		return userRepository.readByUsernameOrGenderOrUseremailidOrUserpasswordOrAddress(filteruser);
	}
	
	public boolean deleteUserByUserEmailId(String emailId)
	{
		Optional<UserInformation> byId=userRepository.findById(emailId);
		try {
			UserInformation userInformation=byId.get();
			userRepository.delete(userInformation);
			return true;
		}
		catch (Exception e) {
			// TODO: handle exception
			return false;
		}
	}

	public UserInformation userLoginEqualsEmailIdPassword(String emailId)
	{
		Optional<UserInformation> byId=userRepository.findById(emailId);
		try {
			UserInformation userInformation=byId.get();
			
			return userInformation;
		}
		catch (Exception e) {
			// TODO: handle exception
			throw new UserException("");
		}
	}
	
	public UserInformation upadteUserByUsingUserDetails(UserInformation userInformation)
	{
		return userRepository.save(userInformation);
	}
	
	public UserInformation getUserByEmail(String emailid)
	{
		return userRepository.findByUseremailid(emailid);
	}
}
