package com.LoginWeb;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ViewUsersDAO {

    private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_management",
                "root",
                "Tiger"
        );
    }

    public static List<ViewUsers> getAllUsers() {
        List<ViewUsers> list = new ArrayList<>();

        try {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM studentlogin");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ViewUsers u = new ViewUsers();

                u.setRno(rs.getInt("Rno"));
                u.setName(rs.getString("Name"));
                u.setBranch(rs.getString("Branch"));
                u.setYear(rs.getString("Year"));
                u.setAddress(rs.getString("Address"));
                u.setPwd(rs.getString("pwd"));
                u.setEmail(rs.getString("email"));
                u.setPhone(rs.getString("Phone"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));

                list.add(u);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
