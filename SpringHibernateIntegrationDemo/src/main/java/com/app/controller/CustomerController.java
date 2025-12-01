package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.entity.Customer;
import com.app.service.CustomerService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("customer")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@GetMapping("/list")
	public String listCustomer(Model theModel) {
		List<Customer> theCustomers = customerService.getCustomers();
		
		theModel.addAttribute("listCust", theCustomers);
		
		return "listCustomers";
	}
	
	@GetMapping("/showForm")
	public String showFormForAdd(Model theModel) {
		Customer customer = new Customer();
		
		theModel.addAttribute("theCustomer", customer);
		return "customerForm";
	}
	
	@PostMapping("/saveCustomer")
	public String saveCustomer(@Valid @ModelAttribute("theCustomer") Customer customer, BindingResult theBindingResult) {
		if(theBindingResult.hasErrors()) {
			return "customerForm";
		}
		else {
			customerService.saveCustomer(customer);
			
			return "redirect:/customer/list";
		}
	}
	
	@GetMapping("/showFormForUpdate")
	public String showFormForUpdate(@RequestParam("customerId") int theId, Model theModel) {
		Customer customer = customerService.getCustomer(theId);
		
		theModel.addAttribute("theCustomer", customer);
		
		return "customerForm";
	}
	
	@GetMapping("/delete")
	public String deleteCustomer(@RequestParam("customerId") int theId) {
		
		Customer customer = customerService.getCustomer(theId);
		
		customerService.deleteCustomer(customer);
		System.out.println("customer:"+customer);
		
		return "redirect:/customer/list";
	}
}
