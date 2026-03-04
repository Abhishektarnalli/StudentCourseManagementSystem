package database_managment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.management.Connection_Pool;

public class Courses {
	public static void insertCourse(int id, String name, int credits) {
		Connection c = null;
		try {
			c = Connection_Pool.receive();
			String sql = "insert into courses values(?,?,?)";
			PreparedStatement pst = c.prepareStatement(sql);
			pst.setInt(1, id);
			pst.setString(2, name);
			pst.setInt(3, credits);

			int rows = pst.executeUpdate();
			System.out.println("Row Inserted Successfully:" + rows);

		}

		catch (SQLException e) {
			e.printStackTrace();
		}
		Connection_Pool.put(c);
	}

	public static void updateCourse(int id, String name, int credits, int choice) {
		Connection c = null;

		try {
			PreparedStatement pst = null;
			c = Connection_Pool.receive();
			String sql1 = "update courses set name=? where id=?";
			String sql2 = "update courses set credits=? where id=?";
			String sql3 = "update courses set name=?,credits=? where id=?";

			switch (choice) {
			case 1:
				pst = c.prepareStatement(sql1);
				pst.setString(1, name);
				pst.setInt(2, id);
				break;
			case 2:
				pst = c.prepareStatement(sql2);
				pst.setInt(1, credits);
				pst.setInt(2, id);
				break;
			case 3:
				pst = c.prepareStatement(sql3);
				pst.setString(1, name);
				pst.setInt(2, credits);
				pst.setInt(3, id);
				break;
			default:
				System.out.println("Select proper choice your option is wrong");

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

	public static void deleteCourse(int id) {
		Connection c = null;
		try {
			c = Connection_Pool.receive();
			String sql = "delete from courses where id=?";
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
	public static void fetchAllCourses() {
		Connection c=null;
		try {
			c=Connection_Pool.receive();
			String sql="select * from courses";
			PreparedStatement pst=c.prepareStatement(sql);
			ResultSet rs=pst.executeQuery(sql);
			System.out.println("\nCourses in DB:");
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getInt("credits"));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		finally {
			Connection_Pool.put(c);
		}
		
	}
	public static void fetchCourseById(int id) {

	    Connection c = null;

	    try {
	        c = Connection_Pool.receive();

	        String sql = "SELECT * FROM courses WHERE id=?";
	        PreparedStatement pst = c.prepareStatement(sql);
	        pst.setInt(1, id);

	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            System.out.println("ID: " + rs.getInt("id"));
	            System.out.println("Name: " + rs.getString("name"));
	            System.out.println("Email: " + rs.getInt("credits"));
	           
	        } else {
	            System.out.println("Course not found");
	        }

	        

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        Connection_Pool.put(c);
	    }
	}

}
