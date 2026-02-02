package com.example.payroll.service;

import com.example.payroll.model.Employee;

public class PayrollService {
	public double processSalary(Employee employee) {
		return employee.calculateSalary(); // polymorphism
	}
}
