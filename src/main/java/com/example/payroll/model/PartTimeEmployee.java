package com.example.payroll.model;


public class PartTimeEmployee extends AbstractEmployee {
	private double hourlyRate;
	private int hoursWorked;


	public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
		super(id, name);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}


	@Override
	public double calculateSalary() {
		return hourlyRate * hoursWorked;
	}


	@Override
	public String getType() { return "Part Time"; }
}
