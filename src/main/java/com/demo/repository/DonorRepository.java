package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.demo.entity.DonorInformation;


public interface DonorRepository extends JpaRepository<DonorInformation, Integer>
{
	
	List<DonorInformation> 	findByAddress(String donorAddress);
	List<DonorInformation> findByBloodgroup(String donorBloodgroup);
	
	DonorInformation getByEmailid(String emailid);
}
