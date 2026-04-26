package com.LoginWeb;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class RequestDao {

	public static Connection getConnection() throws Exception {
		return DB.getCon();
	}

	// Add a request
	public static int addRequest(int studentId, String bookId) {
		int status = 0;
		try {
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO book_requests(studentid, bookid, status) VALUES (?, ?, 'PENDING')");
			ps.setInt(1, studentId);
			ps.setString(2, bookId);
			status = ps.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	// Show all requests for admin
	public static List<RequestBean> getAllRequests() {
		List<RequestBean> list = new ArrayList<>();
		try {
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM book_requests ORDER BY request_id DESC");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				RequestBean r = new RequestBean();
				r.setRequestId(rs.getInt("request_id"));
				r.setStudentId(rs.getInt("studentid"));
				r.setBookId(rs.getString("bookid"));
				r.setDate(rs.getString("request_date"));
				r.setStatus(rs.getString("status"));
				list.add(r);
			}
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	// Update status (Approve / Reject)
	public static int updateStatus(int id, String status) {
		int s = 0;
		try {
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement("UPDATE book_requests SET status=? WHERE request_id=?");
			ps.setString(1, status);
			ps.setInt(2, id);
			s = ps.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}
	
	public static List<RequestBean> getRequestsByStudent(int studentId) {

	    List<RequestBean> list = new ArrayList<>();

	    try {
	        Connection con = getConnection();

	        String sql =
	            "SELECT br.request_id, br.bookid, b.name, br.status, br.request_date " +
	            "FROM book_requests br " +
	            "JOIN books b ON br.bookid = b.bookid " +
	            "WHERE br.studentid = ? " +
	            "ORDER BY br.request_id DESC";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, studentId);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            RequestBean r = new RequestBean();

	            r.setRequestId(rs.getInt("request_id"));
	            r.setBookId(rs.getString("bookid"));
	            r.setBookName(rs.getString("name"));   // ⭐ IMPORTANT
	            r.setDate(rs.getString("request_date"));
	            r.setStatus(rs.getString("status"));

	            list.add(r);
	        }

	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
}
