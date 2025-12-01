package com.app;

public class Employee {
	private int empId;
	private String empName;
	private float salary;
	private Date date_of_joining;
	
	public Employee() {
		System.out.println("In default Employee");
	}
	
	public Employee(int empId, String empName, float salary, Date date_of_joining) {
		System.out.println("In Para Employee");
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.date_of_joining = date_of_joining;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + ", date_of_joining="
				+ date_of_joining + "]";
	}
	
	

}
