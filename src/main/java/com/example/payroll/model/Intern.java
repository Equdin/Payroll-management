package com.example.payroll.model;


public class Intern extends AbstractEmployee {
private double stipend;


public Intern(int id, String name, double stipend) {
super(id, name);
this.stipend = stipend;
}


@Override
public double calculateSalary() {
return stipend;
}


@Override
public String getType() { return "Intern"; }
}
