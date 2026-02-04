package anusha.com;

public class Employee {

	private int employeeId;
	private String name;
	private double basicSalary;
	
	//default constructor 
	public Employee() {
		
	}
	
	//constructor
	public Employee(int employeeId,String name,double basicSalary) {
		this.employeeId = employeeId;
		this.name = name;
		this.basicSalary =basicSalary;
	}
	//setters/ getters
	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}
	
	
	
	
	
	
}
