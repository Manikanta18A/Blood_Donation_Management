package com.demo.DAO;

import java.util.List;
import com.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.demo.entity.DonorInformation;
import com.demo.repository.DonorRepository;

@Repository
public class DonorDAO 
{

	@Autowired
	DonorRepository donorRepository;

	public DonorInformation insertDonorInformationDetails(DonorInformation donorInformation)
	{
		return donorRepository.save(donorInformation);
	}
	
	public  List<DonorInformation> selectAllDonorDetails()
	{
		return donorRepository.findAll();
	}
	
	public List<DonorInformation> selectDonorDetailsByDonorAddress(String donorAddress)
	{
		return donorRepository.findByAddress(donorAddress);
	}
	
	public List<DonorInformation> selectDonorDetailsByDonorBloodGroup(String donorBloodgroup)
	{
		return donorRepository.findByBloodgroup(donorBloodgroup);
	}
	
	public DonorInformation getDonorEmailId(String emailid)
	{
		return donorRepository.getByEmailid(emailid);
	}
}
