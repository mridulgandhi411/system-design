package Solid_Principles.Single_Responsibility_Principle.Bad_Example_SRP;

import lombok.Data;

@Data
public class Employee {
    Integer empId;
    String empName;

    public Employee(Integer empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    //Responsibility 1
    public void printEmployeeDetails(Employee emp) {
        //print All Details
    }

    //Responsibility 2
    public int calculateEmployeeFees() {
        //fees calculation logic
        return  0;
    }

    //Responsibility 3
    public void saveEmployeeToDB() {
        //persist logic
    }
}
