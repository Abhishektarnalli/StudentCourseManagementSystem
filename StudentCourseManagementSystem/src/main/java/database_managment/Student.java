package database_managment;

import java.util.List;
import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.management.Connection_Pool;

public class Student {
	public static void insertStudent(int id, String name, String email, Date dob) {
		Connection c = null;
		try {
			c = Connection_Pool.receive();
			String sql = "insert into students values(?,?,?,?)";
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);
			pst.setString(2, name);
			pst.setString(3, email);
			pst.setDate(4, dob);

			int rows = pst.executeUpdate();
			System.out.println("Row Inserted Successfully:" + rows);

		}

		catch (SQLException e) {
			e.printStackTrace();
		}
		Connection_Pool.put(c);
	}

	public static void insertStudentBatch(List<Object[]> students) {

	    Connection c = null;

	    try {
	        c = Connection_Pool.receive();
	        c.setAutoCommit(false);

	        String sql = "insert into students values(?,?,?,?)";
	        PreparedStatement pst = c.prepareStatement(sql);

	        for (Object[] s : students) {

	            pst.setInt(1, (int) s[0]);
	            pst.setString(2, (String) s[1]);
	            pst.setString(3, (String) s[2]);
	            pst.setDate(4, (Date) s[3]);

	            pst.addBatch();   // 🔥 batch here
	        }

	        try {
	            pst.executeBatch();
	            c.commit();
	            System.out.println("Batch  Execution successfully");
	        } catch (BatchUpdateException e) {
	            c.rollback();
	            System.out.println("Duplicate ID found in batch");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        Connection_Pool.put(c);
	    }
	}

	public static void updateStudent(int id, String name, String email, Date dob, int choice) {
		Connection c = null;

		try {
			c = Connection_Pool.receive();
			PreparedStatement pst = null;
			String sql1 = "update students set name=? where id=?";
			String sql2 = "update students set email=? where id=?";
			String sql3 = "update students set dob=? where id=?";
			String sql4 = "update students set name=?,email=? where id=?";
			String sql5 = "update students set name=?,dob=? where id=?";
			String sql6 = "update students set email=?,dob=? where id=?";
			String sql7 = "update students set name=?,email=?,dob=? where id=?";

			switch (choice) {
			case 1:
				pst = c.prepareStatement(sql1);

				pst.setString(1, name);
				pst.setInt(2, id);
				break;
			case 2:
				pst = c.prepareStatement(sql2);
				pst.setString(1, email);
				pst.setInt(2, id);
				break;
			case 3:
				pst = c.prepareStatement(sql3);
				pst.setDate(1, dob);
				pst.setInt(2, id);
				break;
			case 4:
				pst = c.prepareStatement(sql4);
				pst.setString(1, name);
				pst.setString(2, email);
				pst.setInt(3, id);
				break;
			case 5:
				pst = c.prepareStatement(sql5);
				pst.setString(1, name);
				pst.setDate(2, dob);
				pst.setInt(3, id);
				break;
			case 6:
				pst = c.prepareStatement(sql6);
				pst.setString(1, email);
				pst.setDate(2, dob);
				pst.setInt(3, id);
				break;
			case 7:
				pst = c.prepareStatement(sql7);
				pst.setString(1, name);
				pst.setString(2, email);
				pst.setDate(3, dob);
				pst.setInt(4, id);
				break;
			default:
				System.out.println("select proper choice ");

			}
			int rows = pst.executeUpdate();

			if (rows > 0)
				System.out.println("Student Updated Successfully");
			else
				System.out.println("Student Not Found");

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void deleteStudent(int id) {
		Connection c = null;
		try {
			c = Connection_Pool.receive();
			String sql = "delete from students where id=?";
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);
			int res = pst.executeUpdate();
			System.out.println("rows deleted successfully:" + res);

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void fetchAllStudents() {
		Connection c = null;
		try {
			c = Connection_Pool.receive();
			String sql = "select * from students";
			PreparedStatement pst = c.prepareStatement(sql);
			ResultSet rs = pst.executeQuery(sql);
			System.out.println("\nStudents in DB:");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("email") + "|"
						+ rs.getDate("dob"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}

	}

	public static void fetchStudentById(int id) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();

			String sql = "SELECT * FROM students WHERE id=?";
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {
				System.out.println("ID: " + rs.getInt("id"));
				System.out.println("Name: " + rs.getString("name"));
				System.out.println("Email: " + rs.getString("email"));
				System.out.println("DOB: " + rs.getDate("dob"));
			} else {
				System.out.println("Student not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}

}
