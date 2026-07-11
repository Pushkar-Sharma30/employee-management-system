package com.pushkar.ems.app;

import com.pushkar.ems.model.Employee;
import com.pushkar.ems.service.EmployeeService;
import java.sql.Date;

public class App {
    public static void main(String[] args) {

        Employee employee = new Employee(
                "Rahul",
                "Sharma",
                "rahul@gmail.com",
                "9876543210",
                Date.valueOf("2002-05-10"),
                50000,
                Date.valueOf("2026-07-10"),
                1,
                2,
                "Male",
                "Delhi",
                "Active");

        EmployeeService employeeService = new EmployeeService();
        employeeService.addEmployee(employee);

        Employee fetchedEmployee = employeeService.getEmployeeById(4);
        if (fetchedEmployee != null) {
            System.out.println(fetchedEmployee.getFirstName());
        } else {
            System.out.println("Employee not found.");
        }

    }
}
