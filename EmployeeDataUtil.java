package anusha.com;

public class EmployeeDataUtil {

	public static Employee[]getEmployees() {
		
	Employee[] emp = new Employee[5];
	
	emp[0] = new Employee(101, "Pavan", 500000);
	emp[1] = new Employee(102,"Anil", 10000);
	emp[2] = new Employee(103,"Rathod",20000);
	emp[3] = new Employee(104,"kittu",30000);
	emp[4] = new Employee(105,"Kalyan",40000);
	return emp;
	}	  
	
	
}
