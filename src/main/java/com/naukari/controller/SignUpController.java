package com.naukari.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SignUpController {
	@PostMapping("signup")
	@ResponseBody
	public String doSignUp(@RequestParam("firstName") String firstName,@RequestParam("lastName") String lastName,
			@RequestParam("email") String email) {
		System.out.println("First Name-"+firstName);
		System.out.println("Last Name-"+lastName);
		System.out.println("Email -"+email);
		return "naukari signup done successfully...";
		
	}

}
