package com.pushkar.ems.dao;

import com.pushkar.ems.model.Employee;
import com.pushkar.ems.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    public void addEmployee(Employee employee) throws SQLException {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO employees (" +
                "first_name, " +
                "last_name," +
                "email, " +
                "phone, " +
                "date_of_birth, " +
                "salary, " +
                "hire_date, " +
                "department_id, " +
                "designation_id, " +
                "gender, " +
                "address, " +
                "status " +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, employee.getFirstName());
        ps.setString(2, employee.getLastName());
        ps.setString(3, employee.getEmail());
        ps.setString(4, employee.getPhoneNumber());
        ps.setDate(5, employee.getDateOfBirth());
        ps.setDouble(6, employee.getSalary());
        ps.setDate(7, employee.getHireDate());
        ps.setInt(8, employee.getDepartmentId());
        ps.setInt(9, employee.getDesignationId());
        ps.setString(10, employee.getGender());
        ps.setString(11, employee.getAddress());
        ps.setString(12, employee.getStatus());

        int rowsAffected = ps.executeUpdate();
        // System.out.println(rowsAffected);

        if (rowsAffected > 0) {
            System.out.println("Employee added successfully");
        } else {
            System.out.println("Failed to add employee");
        }

        ps.close();
        con.close();

    }

    public Employee getEmployeeById(int employeeId) throws SQLException {

        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM employees WHERE employee_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, employeeId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Employee employee = new Employee();
            employee.setEmployeeId(rs.getInt("employee_id"));
            employee.setFirstName(rs.getString("first_name"));
            employee.setLastName(rs.getString("last_name"));
            return employee;
        }
        return null;
    }

}
