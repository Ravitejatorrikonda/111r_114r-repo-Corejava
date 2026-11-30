package com.employee;

public class EmployeeProcessor {

	public static void main(String[] args) {
        Employee emp=new Employee(101, "abhinav", "SE", 60000.0, 3);
        System.out.println("Employee Id : "+emp.getEmpId());
        System.out.println("Employee Name : "+emp.getName());
        System.out.println("Employee Desg : "+emp.getDesg());
        System.out.println("Employee Salary : "+emp.getSalary());
        System.out.println("Employee Rating : "+emp.getRating());
        System.out.println("======================");
        
        emp.promoteEmployee("SD");
        
        
        
        
	}

}
