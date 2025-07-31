package Solid_Principles;

import Solid_Principles.Liskov_Substitution_Principle.Bad_Example_LSP.Car;
import Solid_Principles.Liskov_Substitution_Principle.Bad_Example_LSP.Kia;
import Solid_Principles.Single_Responsibility_Principle.Bad_Example_SRP.Employee;
import Solid_Principles.Single_Responsibility_Principle.Good_Example_SRP.dao.EmployeeDao;
import Solid_Principles.Single_Responsibility_Principle.Good_Example_SRP.dao.EmployeeDaoImpl;
import Solid_Principles.Single_Responsibility_Principle.Good_Example_SRP.service.EmployeePrinter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SolidPrinciplesApplication {

	public static void main(String[] args) {
		SpringApplication.run(SolidPrinciplesApplication.class, args);


		//Single Responsibility Principle
		Employee employee = new Employee(1,"Mridul");
		EmployeePrinter employeePrinter = new EmployeePrinter(employee);
		employeePrinter.printEmployeeDetails();
		EmployeeDao employeeDao = new EmployeeDaoImpl();
		employeeDao.saveEmployee(employee);
		System.out.println("----------------------------------");
		//Liskov Substitution Principle
		//Bad Example
		Car car = new Kia(); //We cannot replace the obj with ElectricCar obj
		car.turnOnEngine(); // as this line will throw exception.
		car.accelerate();
		//further usage of car
	}

}
