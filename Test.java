package anusha.com;

public class Test {
	 public static void main(String[] args) {

	        // 1. Get employees from data 
	        Employee[] employees = EmployeeDataUtil.getEmployees();

	        // 2. Create payroll service
	        PayrollService2 payrollService = new PayrollService2();

	        // 3. Loop through employees
	        for (Employee emp : employees) {

	            System.out.println("Employee ID: " + emp.getEmployeeId());
	            System.out.println("Name: " + emp.getName());
	            System.out.println("Basic Salary: " + emp.getBasicSalary());

	            System.out.println("HRA: " + payrollService.calculateHRA(emp));
	            System.out.println("DA: " + payrollService.calculateDA(emp));
	            System.out.println("Bonus: " + payrollService.calculateBonus(emp));
	            System.out.println("Tax: " + payrollService.calculateTax(emp));
	            System.out.println("Total Salary: " + payrollService.calculateTotalSalary(emp));
                System.out.println("I added new line ");
				 System.out.println("hello .....");
				System.out.println(" .....");
				
	            System.out.println("-----------------------------------");
	        }
	  

}
}
