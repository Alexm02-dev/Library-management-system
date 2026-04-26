package com.LoginWeb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDao {
	public static int authenticate(String username, String password) {
		int rno = -1; // Changed variable name to be consistent
		try {
			Connection con = DB.getCon();
			
			// 1. Changed 'id' to 'Rno'
			// 2. Changed 'password' to 'pwd'
			String sql = "SELECT Rno FROM studentlogin WHERE username=? AND pwd=?";
			
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, username);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				// 3. Must match the database column name 'Rno' exactly
				rno = rs.getInt("Rno");
			}
			
			con.close(); 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rno;
	}
}