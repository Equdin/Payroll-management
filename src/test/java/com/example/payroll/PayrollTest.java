package com.example.payroll;


import com.example.payroll.model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PayrollTest {


@Test
void testFullTimeSalary() {
Employee e = new FullTimeEmployee(1, "A", 30000, 5000, 3000, 4000);
assertEquals(34000, e.calculateSalary());
}


@Test
void testPartTimeSalary() {
Employee e = new PartTimeEmployee(2, "B", 500, 40);
assertEquals(20000, e.calculateSalary());
}
}
