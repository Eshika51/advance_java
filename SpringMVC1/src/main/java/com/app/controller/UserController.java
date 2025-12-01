package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/api")
public class UserController {
	
	@RequestMapping("/login")
	public String getForm() {
		return "login-form";
	}
	
//	@RequestMapping(path="/process", method=RequestMethod.POST)
//	public String processForm(HttpServletRequest req, Model theModel) {
//		String user = req.getParameter("username");
//		String pswd = req.getParameter("pswd");
// 		
//		theModel.addAttribute("pswd", pswd);
//		theModel.addAttribute("user", user);
//	
//		return "user-confirmation";
//	}
	
	@RequestMapping(path="/process", method=RequestMethod.POST)
	public String processForm(@RequestParam("username") String user, @RequestParam("pswd") String pswd, Model theModel) {
		theModel.addAttribute("pswd", pswd);
		theModel.addAttribute("user", user);
		
		return "user-confirmation";
	}
}
