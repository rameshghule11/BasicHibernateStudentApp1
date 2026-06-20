package com.vmt2.entity;

public class EmployeeApp2 {

	private int empId;
	private String name;
	private double salary;
	private String dep;
	private String gender;
	private String address;
	
	public EmployeeApp2(int empId,String name,double salary,String dep,String gender,String address) {
		
		this.empId=empId;
		this.name=name;
		this.salary=salary;
		this.dep=dep;
		this.gender=gender;
		this.address=address;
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

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getDep() {
		return dep;
	}

	public void setDep(String dep) {
		this.dep = dep;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
	
	
}
