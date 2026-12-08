public class HourlyEmployee extends Employee {
	private double hoursWorked;
	private double hourlyRate;
	
	public HourlyEmployee(String name, int employeeID, double insuranceDeduction, double hoursWorked, double hourlyRate) {
		super(name, employeeID, insuranceDeduction);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}
	public double getHoursWorked() {
		return hoursWorked;
	}
	public void setHoursWorked(double hoursWorked) {
		this.hoursWorked = hoursWorked;
	}
	public double getHourlyRate() {
		return hourlyRate;
	}
	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}
	@Override
	public double calculatePay() {
		return (hoursWorked * hourlyRate);
		
	}
}
