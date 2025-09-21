package com.example.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.main.entities.BloodDonor;


public interface DonorRepository extends JpaRepository<BloodDonor,Integer>{

	
}
