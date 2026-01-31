package com.example.payroll.model;


public class FullTimeEmployee extends AbstractEmployee {
private double basic, hra, da, tax;


public FullTimeEmployee(int id, String name, double basic, double hra, double da, double tax) {
super(id, name);
this.basic = basic;
this.hra = hra;
this.da = da;
this.tax = tax;
}


@Override
public double calculateSalary() {
return basic + hra + da - tax;
}


@Override
public String getType() { return "Full Time"; }
}
