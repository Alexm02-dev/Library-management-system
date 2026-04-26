package com.LoginWeb;

import java.sql.*;

public class Database {

	public String checkUser(String uname, String pwd) {

	    String role = null;

	    String sql = "SELECT role FROM studentlogin WHERE username=? AND pwd=?";

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");

	        Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/library_management",
	            "root",
	            "Tiger"
	        );

	        PreparedStatement stmt = con.prepareStatement(sql);
	        stmt.setString(1, uname);
	        stmt.setString(2, pwd);

	        ResultSet rs = stmt.executeQuery();

	        if (rs.next()) {
	            role = rs.getString("role");
	        }

	        rs.close();
	        stmt.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return role;
	}
}