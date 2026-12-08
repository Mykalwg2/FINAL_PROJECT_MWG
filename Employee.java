
public abstract class Employee {
	private String name;
	private int employeeID;
	private double insuranceDeduction;
	
	public Employee(String name, int employeeID, double insuranceDeduction) {
		this.name = name;
		this.employeeID = employeeID;
		this.insuranceDeduction = insuranceDeduction;
	}
	public String getName(){
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getEmployeeID() {
		return employeeID;
	}
	public void setEmployeeID(int employeeID) {
		this.employeeID = employeeID;
	}
	public double getInsuranceDeduction() {
		return insuranceDeduction;
	}
	public void setInsuranceDeduction(double insuranceDeduction) {
		this.insuranceDeduction = insuranceDeduction;
	}
	public abstract double calculatePay();
	
	public String toString() {
		return "EmployeeName: " + name  + "\n" + "EmployeeID: " + employeeID + "\n" + "Insurance Deduction: " + insuranceDeduction;
	}
}
