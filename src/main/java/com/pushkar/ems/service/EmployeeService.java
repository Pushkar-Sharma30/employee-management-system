package com.pushkar.ems.service;

import java.sql.SQLException;

import com.pushkar.ems.dao.EmployeeDAO;
import com.pushkar.ems.model.Employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public void addEmployee(Employee employee) {
        try {
            employeeDAO.addEmployee(employee);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Employee getEmployeeById(int employeeId) {
        try {
            return employeeDAO.getEmployeeById(employeeId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
