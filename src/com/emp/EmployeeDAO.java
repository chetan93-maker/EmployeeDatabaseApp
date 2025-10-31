package com.emp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

	public void addEmployee(Employee emp) {
		String query = "INSERT INTO employee(name, department, salary) VALUES (?, ?, ?)";

		try (Connection conn = DBConnection.getConnection(); 
				PreparedStatement ps = conn.prepareStatement(query)) {
			ps.setString(1, emp.getName());
			ps.setString(2, emp.getDepartment());
			ps.setDouble(3, emp.getSalary());
			ps.executeUpdate();
			System.out.println("Employee added succesfully!");

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public List<Employee> getAllEmployee(){
		List<Employee> list =  new ArrayList<>();
		String query = "SELECT * FROM employee";
		try(Connection conn = DBConnection.getConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)){
			while(rs.next()) {
				Employee emp = new Employee(rs.getInt("id"), rs.getString("name"), 
						rs.getString("department"), rs.getDouble("salary"));
				list.add(emp);
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public void UpdateEmployeeSalary(int id, double salary) {
		String query = "UPDATE employee SET salary = ? 	WHERE id = ?";
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(query)){
			ps.setDouble(1, salary);
			ps.setInt(2, id);
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("Salary updated succesfully!");
			}else {
				System.out.println("Employee Not Found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void deleteEmployee(int id) {
		String query = "DELETE FROM employee WHERE id = ?";
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(query)){
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			if(rows > 0) {
				System.out.println("Employee Deleted succesfully!");
			}else {
				System.out.println("Employee Not Found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
