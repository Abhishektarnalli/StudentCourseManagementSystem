package database_managment;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.management.Connection_Pool;

public class Enrollments {
	public static void insertEnrollment(int studentId, int courseId) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();

			String sql = "INSERT INTO enrollments (student_id, course_id, grade) VALUES (?, ?, NULL)";
			PreparedStatement pst = c.prepareStatement(sql);

			pst.setInt(1, studentId);
			pst.setInt(2, courseId);

			int rows = pst.executeUpdate();

			if (rows > 0) {
				System.out.println("Enrollment inserted successfully");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void updateGrade(int studentId, int courseId, String grade) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();

			String sql = "UPDATE enrollments SET grade=? WHERE student_id=? AND course_id=?";
			PreparedStatement pst = c.prepareStatement(sql);

			pst.setString(1, grade);
			pst.setInt(2, studentId);
			pst.setInt(3, courseId);

			int rows = pst.executeUpdate();

			if (rows > 0) {
				System.out.println("Grade updated successfully");
			} else {
				System.out.println("Enrollment not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void deleteEnrollment(int studentId, int courseId) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();

			String sql = "DELETE FROM enrollments WHERE student_id=? AND course_id=?";
			PreparedStatement pst = c.prepareStatement(sql);

			pst.setInt(1, studentId);
			pst.setInt(2, courseId);

			int rows = pst.executeUpdate();

			if (rows > 0) {
				System.out.println("Enrollment deleted successfully");
			} else {
				System.out.println("Enrollment not found");
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void fetchEnrollmentsByStudent(int studentId) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();

			String sql = "SELECT * FROM enrollments WHERE student_id=?";
			PreparedStatement pst = c.prepareStatement(sql);

			pst.setInt(1, studentId);

			ResultSet rs = pst.executeQuery();

			System.out.println("Course ID | Grade");
			System.out.println("------------------");

			while (rs.next()) {
				int courseId = rs.getInt("course_id");
				String grade = rs.getString("grade");

				System.out.println(courseId + " | " + grade);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			Connection_Pool.put(c);
		}
	}
	
	
	public static void assignGrade(int studentId, int courseId, String grade) {

	    Connection c = null;

	    try {
	        c = Connection_Pool.receive();

	        String sql = "{call assign_grade(?,?,?)}";
	        CallableStatement cs = c.prepareCall(sql);

	        cs.setInt(1, studentId);
	        cs.setInt(2, courseId);
	        cs.setString(3, grade);

	        cs.execute();

	        System.out.println("Grade assigned successfully");

	        cs.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        Connection_Pool.put(c);
	    }
	}
	
	public static void getStudentAverage(int studentId) {

	    Connection c = null;

	    try {
	        c = Connection_Pool.receive();

	        String sql = "{ ? = call get_student_avg(?) }";
	        CallableStatement cs = c.prepareCall(sql);

	        //Register return value
	        cs.registerOutParameter(1, java.sql.Types.INTEGER);
	        cs.setInt(2, studentId);

	        cs.execute();

	        int avg = cs.getInt(1);

	        System.out.println("Student Average: " + avg);

	        cs.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        Connection_Pool.put(c);
	    }
	}
	

}
