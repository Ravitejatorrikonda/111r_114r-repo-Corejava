package com.employes;

public class EmployeeMain {

	public static void main(String[] args) {
		Employe emp = new Employe(101, "Surekha", 30000.0, 6);

		EmployeeManager manager = new EmployeeManager("surendra",emp);

		emp.getDetails();
		System.out.println("-------------------");
		
		manager.caliculateEMployeeSalary();
		
		
		

	}

}
