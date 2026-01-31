package com.example.payroll.model;


public abstract class AbstractEmployee implements Employee {
protected int id;
protected String name;


public AbstractEmployee(int id, String name) {
this.id = id;
this.name = name;
}


@Override
public int getId() { return id; }


@Override
public String getName() { return name; }
}
