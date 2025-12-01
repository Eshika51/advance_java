package com.app.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.app.model.Employee;

public class EmployeeDao {
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Found");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javaemp", "root","029906#Es");
		System.out.println("Connection Established");
		
		return con;
	}
	
	public static int saveEmployee(Employee e) throws ClassNotFoundException, SQLException {
		Connection con = EmployeeDao.getConnection();
		PreparedStatement pstmt = con.prepareStatement("insert into emp(fname, lname, email, password, gender, age) values(?,?,?,?,?,?)");
		
		pstmt.setString(1, e.getFname());
		pstmt.setString(2, e.getLname());
		pstmt.setString(3, e.getEmail());
		pstmt.setString(4, e.getPassword());
		pstmt.setString(5, e.getGender());
		pstmt.setString(6, e.getAge());
		
		int i = pstmt.executeUpdate();
		
		return i;
	}
	
	public static List<Employee> getAllEmployee() throws ClassNotFoundException, SQLException{
		List<Employee> list = new ArrayList<Employee>();
		Connection con = EmployeeDao.getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * from emp");
		
		ResultSet rs = pstmt.executeQuery();
		
		while(rs.next()) {
			Employee e = new Employee();
			e.setId(rs.getInt(1));
			e.setFname(rs.getString(2));
			e.setLname(rs.getString(3));
			e.setEmail(rs.getString(4));
			e.setPassword(rs.getString(5));
			e.setGender(rs.getString(6));
			e.setAge(rs.getString(7));
			list.add(e);
		}
		
		return list;
	}
	
	public static Employee getEmployeeById(int id) throws ClassNotFoundException, SQLException {
		Connection con = EmployeeDao.getConnection();
		PreparedStatement pstmt = con.prepareStatement("select * from emp where id = ?");
		
		Employee e = null;
		pstmt.setInt(1, id);
		
		ResultSet rs = pstmt.executeQuery();
		if(rs.next()) {
			e = new Employee();
			e.setId(rs.getInt(1));
			e.setFname(rs.getString(2));
			e.setLname(rs.getString(3));
			e.setEmail(rs.getString(4));
			e.setPassword(rs.getString(5));
			e.setGender(rs.getString(6));
			e.setAge(rs.getString(7));
			
			return e;
		}
		return e;
	}
	
	public static boolean updateEmployee(Employee e) throws ClassNotFoundException, SQLException {
		Connection con = EmployeeDao.getConnection();
		PreparedStatement pstmt = con.prepareStatement("update emp set fname=?, lname=?, email=?, password=?, gender=?, age=? where id=?");
		
		pstmt.setString(1, e.getFname());
		pstmt.setString(2, e.getLname());
		pstmt.setString(3, e.getEmail());
		pstmt.setString(4, e.getPassword());
		pstmt.setString(5, e.getGender());
		pstmt.setString(6, e.getAge());
		pstmt.setInt(7, e.getId());
		
		int i = pstmt.executeUpdate();
		
		if(i==1)
			return true;
		else
			return false;
	}
	
	public static int deleteEmployeeById(Employee e) throws ClassNotFoundException, SQLException {
		Connection con = EmployeeDao.getConnection();
		PreparedStatement pstmt = con.prepareStatement("delete from emp where id=?");
		
		pstmt.setInt(1, e.getId());
		
		int i = pstmt.executeUpdate();
		
		return i;
	}
}
