package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentOperationController {

	@GetMapping("/data")
	public String process(@RequestParam("sno") int no,@RequestParam("sname") String name) {
		System.out.println("sno : "+no +" "+"sname : "+name);
		//return lvn
		return "show_result";
	}
}
