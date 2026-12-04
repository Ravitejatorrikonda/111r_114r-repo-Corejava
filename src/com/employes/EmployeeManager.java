package com.employes;

public class EmployeeManager {
	private String employeeManagerName;
	Employe emp;

	public EmployeeManager(String emploMangerName, Employe emp) {
        this.employeeManagerName=employeeManagerName;
		this.emp = emp;
	}

	public String getEmployeeManagerName() {
		return employeeManagerName;
	}

	public Employe getEmp() {
		return emp;
	}

	public void setEmployeeManagerName(String employeeManagerName) {
		this.employeeManagerName = employeeManagerName;
	}

	public void setEmp(Employe emp) {
		this.emp = emp;
	}
	
	
	public void caliculateEMployeeSalary() {
		if(emp.getEmpSalary() > 20000.0 && (emp.getRating() >4 && emp.getRating() <=5)) {
		System.out.println("Updated salary : "+(emp.getEmpSalary()+(emp.getEmpSalary()*0.20)));
		}else if(emp.getEmpSalary() >= 30000.0 &&(emp.getRating() >5 && emp.getRating() <=7)) {
			System.out.println("Updated salary : "+(emp.getEmpSalary()+(emp.getEmpSalary()*0.30)));
			
		}else if(emp.getEmpSalary() > 50000.0 &&(emp.getRating() >7 && emp.getRating() <=10)) {
			System.out.println("Updated salary : "+(emp.getEmpSalary()+(emp.getEmpSalary()*0.50)));
			
		}else {
			System.out.println("No increment ");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
}
