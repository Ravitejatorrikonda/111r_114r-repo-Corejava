package com.employes;

public class Employe {
	
	private int empId;
	private String empname;
	private double empSalary;
	private int rating;
	public Employe(int empId, String empname, double empSalary, int rating) {
		this.empId = empId;
		this.empname = empname;
		this.empSalary = empSalary;
		this.rating=rating;
		System.out.println("EMployee Profole created...");
	}
	public int getEmpId() {
		return empId;
	}
	public String getEmpname() {
		return empname;
	}
	public double getEmpSalary() {
		return empSalary;
	}
	
	public int getRating() {
		return rating;
	}
	
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public void setEmpSalary(double empSalary) {
		this.empSalary = empSalary;
	}
	
	public void setRating(int rating) {
		this.rating=rating;
	}
	
	
	public void getDetails() {
		System.out.println("Employee Name : "+ this.empname);
		System.out.println("Employee ID : "+ this.empId);
		System.out.println("Employee Salary : "+ this.empSalary);
		System.out.println("EMployee Rating : "+ this.rating);
	}
	
	

}
