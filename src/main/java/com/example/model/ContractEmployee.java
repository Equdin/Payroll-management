package com.example.payroll.model;


public class ContractEmployee extends AbstractEmployee {
private double fixedPay;


public ContractEmployee(int id, String name, double fixedPay) {
super(id, name);
this.fixedPay = fixedPay;
}


@Override
public double calculateSalary() {
return fixedPay;
}


@Override
public String getType() { return "Contract"; }
}
