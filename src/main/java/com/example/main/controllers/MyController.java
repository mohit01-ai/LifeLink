package com.example.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.main.entities.BloodDonor;
import com.example.main.services.MyServices;



@Controller
public class MyController {

	@Autowired
	private MyServices serv;
	@GetMapping("/")
	public String openIndxPage() {
		return "index";
	}
	
	@GetMapping("/getDonorPage")
	public String openRegistrationpage(Model model) {
		model.addAttribute("donor",new BloodDonor());
		return "donorReg";
	}
	
	
	@PostMapping("/donorRegistration")
	public String submitDonorDetails(@ModelAttribute("donor") BloodDonor donor,Model model) {
		boolean status = serv.registerationPage(donor);
		
		if(status) {
			model.addAttribute("successMsg","Registration Conpleted! Thanks");
		}else {
			model.addAttribute("errorMsg","Registration mnot completed due to some error");
		}
	
		return "donorReg";
	}
}
