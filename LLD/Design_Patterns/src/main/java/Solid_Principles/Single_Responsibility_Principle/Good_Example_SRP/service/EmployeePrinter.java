package Solid_Principles.Single_Responsibility_Principle.Good_Example_SRP.service;

import Solid_Principles.Single_Responsibility_Principle.Bad_Example_SRP.Employee;

public class EmployeePrinter {

    Employee employee;

    public EmployeePrinter(Employee employee) {
        this.employee = employee;
    }

    public void printEmployeeDetails() {
        System.out.println(employee.toString());
    }
}
