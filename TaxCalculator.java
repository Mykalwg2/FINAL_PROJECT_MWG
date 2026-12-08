
public class TaxCalculator {
	private double kentuckyRate;
	private double socialSecurityRate;
	private double medicareRate;
	
	public TaxCalculator() {
		kentuckyRate = 0.035;
		socialSecurityRate = 0.062;
		medicareRate = 0.0145;	
	}

	public double getKentuckyRate() {
		return kentuckyRate;
	}

	public void setKentuckyRate(double kentuckyRate) {
		this.kentuckyRate = kentuckyRate;
	}

	public double getSocialSecurityRate() {
		return socialSecurityRate;
	}

	public void setSocialSecurityRate(double socialSecurityRate) {
		this.socialSecurityRate = socialSecurityRate;
	}

	public double getMedicareRate() {
		return medicareRate;
	}

	public void setMedicareRate(double medicareRate) {
		this.medicareRate = medicareRate;
	}
	public double calculateFederalTax(double grossPay) {
		double annualIncome = grossPay * 52.0;
		double taxableIncome = Math.max(0, annualIncome - 16100);
		double annualFederalTax = 0.0;
		if (taxableIncome <= 12400) {
			annualFederalTax = taxableIncome * 0.10;
		}
		else if (taxableIncome <= 50400) {
			annualFederalTax = 1240 + (taxableIncome - 12400)* 0.12;
		}
		else if (taxableIncome <= 105700) {
			annualFederalTax = 5800 + (taxableIncome - 50400) * 0.22;
		}
		else if (taxableIncome <= 201775) {
			annualFederalTax = 17966 + (taxableIncome - 105700) * 0.24;
		}
		else if (taxableIncome <= 256225) {
			annualFederalTax = 41024 + (taxableIncome - 201775) * 0.32;
		}
		else if (taxableIncome <= 640600) {
			annualFederalTax = 58448 + (taxableIncome - 256225) * 0.35;
		}
		else {
			annualFederalTax = 192979.25 + (taxableIncome - 640600) * 0.37;
		}
		return annualFederalTax / 52.0;
	}
	public double calculateKentuckyTax(double grossPay) {
		double kentuckyTax = grossPay * kentuckyRate;
		return kentuckyTax;
	}
	public double calculateSocialSecurity(double grossPay) {
		double socialSecurityTax = grossPay * socialSecurityRate;
		return socialSecurityTax;
	}
	public double calculateMedicare(double grossPay) {
		double medicareTax = grossPay * medicareRate;
		return medicareTax;
	}
	public double calculateTotalDeductions(Employee employee ) {
		double grossPay = employee.calculatePay();
		double totalDeductions = 0.0;
		totalDeductions = calculateKentuckyTax(grossPay) + calculateSocialSecurity(grossPay) + calculateMedicare(grossPay) + employee.getInsuranceDeduction() + calculateFederalTax(grossPay);;
		return totalDeductions;

	}
}

