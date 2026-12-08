import java.util.Scanner;

import java.util.ArrayList;

public class Application {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		ArrayList<HourlyEmployee> hourlyEmployee = new ArrayList<>();
		ArrayList<SalaryEmployee> salaryEmployee = new ArrayList<>();

		while (true) {
		
		System.out.println("==== Employee Payroll System ====");
		System.out.println("1. Hourly Employees");
		System.out.println("2. Salary Employees");
		System.out.println("3. View All Employees");
		System.out.println("4. Exit");
		System.out.println("Enter your choice:");
		int choice = scnr.nextInt();
		
		
		
		
		
			if (choice == 1) {
		    while (true) {
		    	System.out.println("==== Hourly Employee Menu ====");
		    	System.out.println("1. Add Employee");
		    	System.out.println("2. Edit Employee");
		    	System.out.println("3. Check Employee");
		    	System.out.println("4. Return to Main Menu");
		    	System.out.println("Enter your choice:");
		    	int hourlyChoice = scnr.nextInt();
		    	
		    		if (hourlyChoice == 1) {
		    			System.out.println("Add Employee");
		    			scnr.nextLine();
		    			System.out.println("Enter Employee Name:");
		    			String name = scnr.nextLine();
		    			System.out.println("Enter Hourly Pay Rate:");
		    			double hourlyRate = scnr.nextDouble();
		    			System.out.println("Enter Hours Worked:");
		    			double hoursWorked = scnr.nextDouble();
		    			System.out.println("Enter Employee ID:");
		    			int employeeID = scnr.nextInt();
		    			System.out.println("Enter Employee Insurance Deduction: ");
		    			double insuranceDeduction = scnr.nextDouble();
		    			HourlyEmployee employee = new HourlyEmployee(name, employeeID, insuranceDeduction, hoursWorked, hourlyRate);
		    			hourlyEmployee.add(employee);
		    		}
		    		else if(hourlyChoice == 2) {
		    			if (hourlyEmployee.isEmpty()) {
		    		        System.out.println("No hourly employees found.");
		    		    }
		    		    else {
		    		        System.out.println("==== Edit Hourly Employee ====");

		    		        for (int i = 0; i < hourlyEmployee.size(); i++) {
		    		            HourlyEmployee employee = hourlyEmployee.get(i);

		    		            System.out.println((i + 1) + ". " + employee.getName()
		    		                    + " | ID: " + employee.getEmployeeID());
		    		        }

		    		        System.out.println("Enter employee number:");
		    		        int employeeChoice = scnr.nextInt();
		    		        employeeChoice--;

		    		        if (employeeChoice >= 0 && employeeChoice < hourlyEmployee.size()) {
		    		            HourlyEmployee selectedEmployee = hourlyEmployee.get(employeeChoice);

		    		            while (true) {
		    		            	System.out.println("==== Edit " + selectedEmployee.getName() + " ====");
		    		            	System.out.println("1. Edit Name");
		    		            	System.out.println("2. Edit Hourly Rate");
		    		            	System.out.println("3. Edit Hours Worked");
		    		            	System.out.println("4. Edit Insurance Deduction");
		    		            	System.out.println("5. Edit Employee ID");
		    		            	System.out.println("6. Return to Hourly Menu");
		    		            	System.out.println("Enter your choice:");

		    		            	int editChoice = scnr.nextInt();

		    		            	if (editChoice == 6) {
		    		            		break;
		    		            	}

		    		            	else if (editChoice == 1) {
		    		            		scnr.nextLine();
		    		            		System.out.println("Enter new name:");
		    		            		String newName = scnr.nextLine();

		    		            		selectedEmployee.setName(newName);
		    		            		System.out.println("Employee name updated!");
		    		            	}
		    		            	else if (editChoice == 2) {
		    		            		System.out.println("Enter new hourly rate:");
		    		            		double newRate = scnr.nextDouble();

		    		            		selectedEmployee.setHourlyRate(newRate);
		    		            		System.out.println("Hourly rate updated!");
		    		           		}
		    		            	else if (editChoice == 3) {
		    		            		System.out.println("Enter new hours worked:");
		    		            		double newHours = scnr.nextDouble();
    
		    		            		selectedEmployee.setHoursWorked(newHours);
		    		            		System.out.println("Hours worked updated!");
		    		            	}	
		    		            	else if (editChoice == 4) {
		    		            		System.out.println("Enter new insurance deduction:");
		    		            		double newInsurance = scnr.nextDouble();
		    		            		
		    		            		selectedEmployee.setInsuranceDeduction(newInsurance);
		    		            		System.out.println("Insurance deduction updated!");
		    		            	}

		    		            	else if (editChoice == 5) {
		    		            		System.out.println("Enter new Employee ID:");
		    		            		int newID = scnr.nextInt();

		    		            		selectedEmployee.setEmployeeID(newID);
		    		            		System.out.println("Employee ID updated!");
		    		            	}

		    		            	else {
		    		            		System.out.println("Invalid Choice");
		    		            	}

		    		            }


		    		            System.out.println("Selected Employee: " + selectedEmployee.getName());
		    		        }
		    		        else {
		    		            System.out.println("Invalid Employee Selection");
		    		        }
		    		    }		    		}
		    		else if (hourlyChoice == 3) {
		    			System.out.println("Check Employee Menu");
		    			if (hourlyEmployee.isEmpty()) {
		    				System.out.println("No hourly employees found.");
		    			}
		    			else {
		    				System.out.println("==== Hourly Employees ====");
		    				for(int i = 0; i < hourlyEmployee.size(); i++) {
		    					HourlyEmployee employee = hourlyEmployee.get(i);
		    					
		    					System.out.println((i + 1) + ". " + employee.getName() + " | ID: " + employee.getEmployeeID());
		    				}
		    				System.out.println("Enter employee number");
		    				int employeeChoice = scnr.nextInt();
		    				employeeChoice = employeeChoice - 1; 
		    				if (employeeChoice >= 0 && employeeChoice < hourlyEmployee.size()) {
		    					HourlyEmployee selectedEmployee = hourlyEmployee.get(employeeChoice);

		    					while (true) {
		    						System.out.println("==== " + selectedEmployee.getName() + " ====");
		    						System.out.println("1. Check Paystub");
		    						System.out.println("2. Check Hours Worked");
		    						System.out.println("3. Check Deductions");
		    						System.out.println("4. Return to Employee List");
		    						System.out.println("Enter your choice:");

		    						int checkChoice = scnr.nextInt();

		    						if (checkChoice == 1) {
		    								double grossPay = selectedEmployee.calculatePay();
		    								double insurance = selectedEmployee.getInsuranceDeduction();

		    							    System.out.println("==== Employee Paystub ====");
		    							    System.out.println("Employee: " + selectedEmployee.getName());
		    							    System.out.println("Employee ID: " + selectedEmployee.getEmployeeID());
		    							    System.out.println("Hours Worked: " + selectedEmployee.getHoursWorked());
		    							    System.out.println("Hourly Rate: $" + selectedEmployee.getHourlyRate());
		    							    System.out.printf("Gross Pay: $%.2f%n", grossPay);
		    							    System.out.printf("Insurance Deduction: $%.2f%n", insurance);
		    							    

		    							    TaxCalculator tax = new TaxCalculator();

		    							    double totalDeductions = tax.calculateTotalDeductions(selectedEmployee);
		    							    double netPay = grossPay - totalDeductions;

		    							    System.out.printf("Total Deductions: $%.2f%n", totalDeductions);
		    							    System.out.printf("Net Pay: $%.2f%n", netPay);


		    			
		    						}
		    						else if (checkChoice == 2) {
		    							System.out.println("==== Hours Worked ====");
		    						    System.out.println("Employee: " + selectedEmployee.getName());
		    						    System.out.println("Hours Worked: " + selectedEmployee.getHoursWorked());
		    						    System.out.printf("Hourly Rate: $%.2f%n", selectedEmployee.getHourlyRate());		    						}
		    						else if (checkChoice == 3) {


		    							TaxCalculator tax = new TaxCalculator();

		    							double grossPay = selectedEmployee.calculatePay();

		    							double federalTax = tax.calculateFederalTax(grossPay);
		    							double kentuckyTax = tax.calculateKentuckyTax(grossPay);
		    							double socialSecurity = tax.calculateSocialSecurity(grossPay);
		    							double medicare = tax.calculateMedicare(grossPay);
		    							double insurance = selectedEmployee.getInsuranceDeduction();

		    							double totalDeductions = tax.calculateTotalDeductions(selectedEmployee);
    
		    							System.out.println("==== Employee Deductions ====");
		    							System.out.println("Employee: " + selectedEmployee.getName());

		    							System.out.printf("Federal Tax: $%.2f%n", federalTax);
		    							System.out.printf("Kentucky Tax: $%.2f%n", kentuckyTax);
		    							System.out.printf("Social Security: $%.2f%n", socialSecurity);
		    							System.out.printf("Medicare: $%.2f%n", medicare);
		    							System.out.printf("Insurance: $%.2f%n", insurance);
		    							System.out.println("----------------------------");
		    							System.out.printf("Total Deductions: $%.2f%n", totalDeductions);
		    						}
		    						
		    						else if (checkChoice == 4) {
		    							System.out.println("Returning to Employee List");
		    							break;
		    						}
		    						else {
		    							System.out.println("Invalid Choice");
		    						}
		    					}

		    				}
		    				else {
		    				    System.out.println("Invalid Employee Selection");
		    				}
		    			}
		    		}
		    		else if (hourlyChoice == 4) {
		    			System.out.println("Returning to Main Menu");
		    			 break;
		    		}
		    		else {
		    			System.out.println("Invalid Choice");
		    		}
		    }
		}

					else if (choice == 2) {

						while (true) {
							System.out.println("\n==== Salary Employee Menu ====");
							System.out.println("1. Add Employee");
							System.out.println("2. Edit Employee");
							System.out.println("3. Check Employee");
							System.out.println("4. Return to Main Menu");
							System.out.println("Enter your choice:");
							
							int salaryChoice = scnr.nextInt();

							
							if (salaryChoice == 1) {
								System.out.println("==== Add Salary Employee ====");

								scnr.nextLine();

								System.out.println("Enter Employee Name:");
								String name = scnr.nextLine();

								System.out.println("Enter Annual Salary:");
								double annualSalary = scnr.nextDouble();
            
								System.out.println("Enter Employee ID:");
								int employeeID = scnr.nextInt();

								System.out.println("Enter Employee Insurance Deduction:");
								double insuranceDeduction = scnr.nextDouble();

								SalaryEmployee employee = new SalaryEmployee(
										name, employeeID, insuranceDeduction, annualSalary
										);

								salaryEmployee.add(employee);
								System.out.println("Salary Employee Added!");
								}

							
							else if (salaryChoice == 2) {
								if (salaryEmployee.isEmpty()) {
									System.out.println("No salary employees found.");
								}
								else {
									System.out.println("==== Edit Salary Employee ====");

									for (int i = 0; i < salaryEmployee.size(); i++) {
										SalaryEmployee employee = salaryEmployee.get(i);
                	
										System.out.println((i + 1) + ". " + employee.getName()
										+ " | ID: " + employee.getEmployeeID());
									}

									System.out.println("Enter employee number:");
									int employeeChoice = scnr.nextInt() - 1;

									if (employeeChoice >= 0 && employeeChoice < salaryEmployee.size()) {
										SalaryEmployee selectedEmployee = salaryEmployee.get(employeeChoice);

										while (true) {
											System.out.println("\n==== Edit " + selectedEmployee.getName() + " ====");
											System.out.println("1. Edit Name");
											System.out.println("2. Edit Annual Salary");
											System.out.println("3. Edit Insurance Deduction");
											System.out.println("4. Edit Employee ID");
											System.out.println("5. Return to Salary Menu");
											System.out.println("Enter your choice:");

											int editChoice = scnr.nextInt();

											if (editChoice == 1) {
												scnr.nextLine();
                            
												System.out.println("Enter new name:");
												String newName = scnr.nextLine();

												selectedEmployee.setName(newName);
												System.out.println("Employee name updated!");
											}
											else if (editChoice == 2) {
												System.out.println("Enter new annual salary:");
												double newSalary = scnr.nextDouble();

												selectedEmployee.setAnnualSalary(newSalary);
												System.out.println("Annual salary updated!");
											}
											else if (editChoice == 3) {
												System.out.println("Enter new insurance deduction:");
												double newInsurance = scnr.nextDouble();

												selectedEmployee.setInsuranceDeduction(newInsurance);
												System.out.println("Insurance deduction updated!");
											}
											else if (editChoice == 4) {
												System.out.println("Enter new Employee ID:");
												int newID = scnr.nextInt();

												selectedEmployee.setEmployeeID(newID);
												System.out.println("Employee ID updated!");
											}
											else if (editChoice == 5) {
												break;
											}
											else {
												System.out.println("Invalid Choice");
											}
										}
									}
									else {
										System.out.println("Invalid Employee Selection");
									}
								}
							}

							else if (salaryChoice == 3) {
								if (salaryEmployee.isEmpty()) {
									System.out.println("No salary employees found.");
								}
								else {
									System.out.println("==== Salary Employees ====");
                
									for (int i = 0; i < salaryEmployee.size(); i++) {
										SalaryEmployee employee = salaryEmployee.get(i);

										System.out.println((i + 1) + ". " + employee.getName()
										+ " | ID: " + employee.getEmployeeID());
									}
									
									System.out.println("Enter employee number:");
									int employeeChoice = scnr.nextInt() - 1;

									if (employeeChoice >= 0 && employeeChoice < salaryEmployee.size()) {
										SalaryEmployee selectedEmployee = salaryEmployee.get(employeeChoice);

										while (true) {
											System.out.println("\n==== " + selectedEmployee.getName() + " ====");
											System.out.println("1. Check Paystub");
											System.out.println("2. Check Salary");
											System.out.println("3. Check Deductions");
											System.out.println("4. Return to Salary Menu");
											System.out.println("Enter your choice:");

											int checkChoice = scnr.nextInt();

											
											if (checkChoice == 1) {
												double grossPay = selectedEmployee.calculatePay();
												double insurance = selectedEmployee.getInsuranceDeduction();
                            
												TaxCalculator tax = new TaxCalculator();

												double totalDeductions =
                            		tax.calculateTotalDeductions(selectedEmployee);

												double netPay = grossPay - totalDeductions;

												System.out.println("==== Salary Employee Paystub ====");
												System.out.println("Employee: " + selectedEmployee.getName());
												System.out.println("Employee ID: " + selectedEmployee.getEmployeeID());

												System.out.printf("Annual Salary: $%.2f%n",
														selectedEmployee.getAnnualSalary());
												System.out.printf("Weekly Gross Pay: $%.2f%n", grossPay);
												System.out.printf("Insurance Deduction: $%.2f%n", insurance);
												System.out.printf("Total Deductions: $%.2f%n", totalDeductions);
												System.out.printf("Weekly Net Pay: $%.2f%n", netPay);
											}
                        
											else if (checkChoice == 2) {
												System.out.println("==== Employee Salary ====");
												System.out.println("Employee: " + selectedEmployee.getName());

												System.out.printf("Annual Salary: $%.2f%n",
														selectedEmployee.getAnnualSalary());
												System.out.printf("Weekly Gross Pay: $%.2f%n",
														selectedEmployee.calculatePay());
											}

                        
											else if (checkChoice == 3) {
												TaxCalculator tax = new TaxCalculator();

												double grossPay = selectedEmployee.calculatePay();

												double federalTax = tax.calculateFederalTax(grossPay);
												double kentuckyTax = tax.calculateKentuckyTax(grossPay);
												double socialSecurity = tax.calculateSocialSecurity(grossPay);
												double medicare = tax.calculateMedicare(grossPay);
												double insurance = selectedEmployee.getInsuranceDeduction();

												double totalDeductions =  tax.calculateTotalDeductions(selectedEmployee);

												System.out.println("==== Salary Employee Deductions ====");
												System.out.println("Employee: " + selectedEmployee.getName());

												System.out.printf("Federal Tax: $%.2f%n", federalTax);
												System.out.printf("Kentucky Tax: $%.2f%n", kentuckyTax);
												System.out.printf("Social Security: $%.2f%n", socialSecurity);
												System.out.printf("Medicare: $%.2f%n", medicare);
												System.out.printf("Insurance: $%.2f%n", insurance);
												System.out.println("----------------------------");
												System.out.printf("Total Deductions: $%.2f%n", totalDeductions);
											}
											else if (checkChoice == 4) {
												break;
											}
											else {
												System.out.println("Invalid Choice");
											}
										}
									}
											else {
												System.out.println("Invalid Employee Selection");
											}
								}
							}

        
							else if (salaryChoice == 4) {
								break;
							}
							else {
								System.out.println("Invalid Choice");
							}
						}
					

		}

					else if (choice == 3) {
						System.out.println("==== All Employees ====");

						System.out.println("==== Hourly Employees ====");
						if (hourlyEmployee.isEmpty()) {
							System.out.println("No hourly employees found.");
						}
						else {
							for (HourlyEmployee employee : hourlyEmployee) {
								System.out.println("Name: " + employee.getName()
								+ " | ID: " + employee.getEmployeeID());
								System.out.printf("Weekly Gross Pay: $%.2f%n",
										employee.calculatePay());
							}
						}

						System.out.println("==== Salary Employees ====");
						if (salaryEmployee.isEmpty()) {
							System.out.println("No salary employees found.");
						}
						else {
							for (SalaryEmployee employee : salaryEmployee) {
								System.out.println("Name: " + employee.getName()
								+ " | ID: " + employee.getEmployeeID());
								System.out.printf("Weekly Gross Pay: $%.2f%n",
										employee.calculatePay());
							}
						}
						
					}

			else if (choice == 4) {
			System.out.println("Exiting Program");
			break;
		}
			else {
			System.out.println("Invalid Choice");
		}
		
		}
		
	}

}
