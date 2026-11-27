package com.oops.inheritance;

public class EmpSetterGitter {
	
	private int id;
	private String empName;
	private double salary;
	
	public EmpSetterGitter(int id,String empName,double salary) {
		this.id = id;
		this.empName = empName;
		this.salary = salary;
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmpNmae() {
		return empName;
	}
	public void setEmpNmae(String empNmae) {
		this.empName = empNmae;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	

}
