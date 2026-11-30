package com.employee;

public class Employee {
	
	int empId;
	String name;
	String desg;
	double salary;
	int rating;
	
	public Employee(int empId,String name,String desg,double salary,int rating) {
		this.empId=empId;
		this.name=name;
		this.desg=desg;
		this.salary=salary;
		this.rating=rating;
		System.out.println("employee profile has been created...");
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesg() {
		return desg;
	}

	public void setDesg(String desg) {
		this.desg = desg;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}
	
	
	public void promoteEmployee(String desg) {
		if(rating >= 4) {
			this.salary=salary+salary*0.2;
			this.desg=desg;
			System.out.println(this.desg);
			System.out.println("updated salary : "+ this.salary);
		}else {
			System.out.println("No pramotion");
		}
	}
	
	
	
	

}
