package com.example.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.main.entities.BloodDonor;
import com.example.main.repositories.DonorRepository;

@Service
public class MyServicesImpl implements MyServices {

	@Autowired
	private DonorRepository dRepo;

	@Override
	public boolean registerationPage(BloodDonor don) {

		try {
			dRepo.save(don);
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}

}
