package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.demo.entity.UserInformation;

public interface UserRepository extends JpaRepository<UserInformation, String>
{
	List<UserInformation> getByUsername(String name);
	List<UserInformation> findByGender(String userGender);
	
	UserInformation findByUseremailid(String emailid);
	
	
	@Query("Select user from UserInformation user where user.username=?1or user.gender=?1or    user.useremailid=?1  or user.userpassword=?1or user.address=?1")
	
	List<UserInformation> readByUsernameOrGenderOrUseremailidOrUserpasswordOrAddress(String filteruser);
	
	
}
