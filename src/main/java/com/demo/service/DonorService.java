package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.demo.DAO.DonorDAO;
import com.demo.DAO.UserDAO;
import com.demo.config.DonorEmailConfig;
import com.demo.entity.DonorInformation;
import com.demo.exception.DonorException;

@Service
public class DonorService
{
	@Autowired
	DonorDAO donorDAO;
	
	@Autowired
	DonorEmailConfig donorEmailConfig;
	
	public DonorInformation donorRegistrationDataInsertSelect(DonorInformation donorInformation)
	{
		List<DonorInformation> allDonors = donorDAO.selectAllDonorDetails();
        DonorInformation donor=new DonorInformation();
        
        // Validate mobile number
        for (DonorInformation d : allDonors)
        {
            if (d.getMobilenumber() == donorInformation.getMobilenumber()) 
            {
                throw new DonorException("Mobile Number Already Exists.");
            }
        }
        donor.setMobilenumber(donorInformation.getMobilenumber());

        // Validate name
        if (donorInformation.getName() == null || donorInformation.getName().isEmpty())
        {
            throw new DonorException("Donor name cannot be empty.");
        } 
        else
        {
            donor.setName(donorInformation.getName());
        }

        // Validate age
        if (donorInformation.getAge() < 18 || donorInformation.getAge() > 50) {
            throw new DonorException("Donor age must be between 18 and 50.");
        }
        else
        {
            donor.setAge(donorInformation.getAge());
        }

        // Other fields
        donor.setGender(donorInformation.getGender());
        donor.setAddress(donorInformation.getAddress());
        donor.setBloodgroup(donorInformation.getBloodgroup());
        
        //Email ID
        donor.setEmailid(donorInformation.getEmailid());
        
//        long emailidcount=allDonors.stream().filter((donorMail) -> donorMail.getEmailid().equals(donorInformation.getEmailid())).count();
//        
//        if(emailidcount == 0)
//        {
//        	DonorInformation details=donorDAO.insertDonorInformationDetails(donorInformation);
//        	
//        	if(details.getId()!=0)
//        	{
//        		donorEmailConfig.sendTextMsg(details.getEmailid(), details.getName()+" Need Blood Please If you ready to donate blood please responed This is My Contact Number "+details.getMobilenumber());
//        		
////        		return new ResponseEntity<DonorInformation>(details,HttpStatus.OK);
//        		throw new DonorException("Donor EmailId OK 202");
//        	}
//        	else
//        	{
//        		throw new DonorException("Donor EmailId INTERNAL_SERVER_ERROR 404");
//        	}
//        }
//        else
//        {
//        	throw new DonorException("EmailId Already Existed....");
//        }
        
        return donorDAO.insertDonorInformationDetails(donor);
    }
	
	public List<DonorInformation> allDonorDetails()
	{
		return donorDAO.selectAllDonorDetails();
	}
	
	public List<DonorInformation> getDonorDetailsByUsingAddress(String donorAddress)
	{
		return donorDAO.selectDonorDetailsByDonorAddress(donorAddress);
	}
	public List<DonorInformation> getDonorDetailsByUsingBloodGroup(String donorBloodgroup)
	{
		return donorDAO.selectDonorDetailsByDonorBloodGroup(donorBloodgroup);
	}
	
	public void sendEmailToDonor(String to)
    {
		DonorInformation details=donorDAO.getDonorEmailId(to);
		if(details !=null)
		{
	        String text = details.getName()+" : Thank you for registering as a blood donor! We appreciate your support.\n" +
                    "Please donate blood if you are fit to donate.\n" +
                    "Contact: "+details.getMobilenumber();
	        
	        donorEmailConfig.sendTextMsg(to, text);
	        
		}
		else
		{
			throw new DonorException("NO Donor Found with this Email ID  : "+to);
		}
    }
	
}
