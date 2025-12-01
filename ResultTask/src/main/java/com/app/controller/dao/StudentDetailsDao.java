package com.app.controller.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.app.model.StudentDetails;

public class StudentDetailsDao {

	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Found");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/resulttask", "root","029906#Es");
		System.out.println("Connection Established");
		
		return con;
	}
	
	public static int saveDeatails(StudentDetails s) throws ClassNotFoundException, SQLException {
		Connection con = StudentDetailsDao.getConnection();
		
		PreparedStatement pstmt = con.prepareStatement("insert into student values(?,?,?,?,?,?,?)");
		pstmt.setString(1, s.getPrno());
		pstmt.setString(2, s.getName());
		pstmt.setInt(3, s.getMathematics());
		pstmt.setInt(4, s.getChemistry());
		pstmt.setInt(5, s.getPhysics());
		pstmt.setInt(6, s.getEnglish());
		pstmt.setInt(7, s.getComputerScience());
		
		int i = pstmt.executeUpdate();
		
		return i;
	}
	
	@SuppressWarnings("null")
	public static StudentDetails fetchDetails(String prno) throws ClassNotFoundException, SQLException {
		Connection con = StudentDetailsDao.getConnection();
		
		PreparedStatement pstmt = con.prepareStatement("select * from student where prno = ?");
		pstmt.setString(1, prno);
		
		ResultSet rs = pstmt.executeQuery();
		StudentDetails sd = new StudentDetails();
		
		while(rs.next()) {
 			sd.setPrno(rs.getString(1));
			sd.setName(rs.getString(2));
			sd.setMathematics((Integer.parseInt(rs.getString(3))));
			sd.setChemistry(Integer.parseInt(rs.getString(4)));
			sd.setPhysics(Integer.parseInt(rs.getString(5)));
			sd.setEnglish(Integer.parseInt(rs.getString(6)));
			sd.setComputerScience(Integer.parseInt(rs.getString(7)));
		}
 		return sd;
	}
}
