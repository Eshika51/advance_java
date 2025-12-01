package com.app.dao;

import java.util.List;

import com.app.entity.Customer;

public interface CustomerDao {
	public List<Customer> getCustomers();
	public void saveCustomer(Customer customer);
	public Customer getCustomer(int theId);
	public void deleteCustomer(Customer customer);
}
