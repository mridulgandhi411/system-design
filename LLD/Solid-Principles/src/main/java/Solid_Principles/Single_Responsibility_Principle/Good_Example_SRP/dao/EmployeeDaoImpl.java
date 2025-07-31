package Solid_Principles.Single_Responsibility_Principle.Good_Example_SRP.dao;

import Solid_Principles.Single_Responsibility_Principle.Bad_Example_SRP.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
    @Override
    public void saveEmployee(Employee employee) {
        System.out.println("Employee Details Saved");
    }
}
