
public class SalaryEmployee extends Employee {
	private double annualSalary;
	
	public SalaryEmployee(String name, int employeeID, double insuranceDeduction, double annualSalary) {
		super(name, employeeID, insuranceDeduction);
		this.annualSalary = annualSalary;
	}
	public double getAnnualSalary() {
		return annualSalary;
	}
	public void setAnnualSalary(double annualSalary) {
		this.annualSalary = annualSalary;
	}
	@Override
	public double calculatePay() {
		return annualSalary / 52.0;
	}
}
