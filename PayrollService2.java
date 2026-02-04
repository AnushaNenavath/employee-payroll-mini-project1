package anusha.com;

public class PayrollService2 {

          //method 1
	 public double  calculateHRA(Employee emp){
		return (20.0/100)*emp.getBasicSalary();
	}
	//method 2
  public double calculateDA(Employee emp) {
		return (10.0/100)*emp.getBasicSalary();
	}
	//method 3
	public double  calculateBonus(Employee emp) {
		return (5.0/100)*emp.getBasicSalary();
	}
	//method 4
  public double  calculateTax(Employee emp) {
	double grossSalary = 
			emp.getBasicSalary()
			+calculateHRA(emp)
			+calculateDA(emp)
			+calculateBonus(emp);
	return (5.0/100)*grossSalary;
		
	}

	//method 5
public double  calculateTotalSalary(Employee emp) {
	return emp.getBasicSalary()
		+calculateHRA(emp)
		+calculateDA(emp)
		+calculateBonus(emp)
		-calculateTax(emp);
		}
}
