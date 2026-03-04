package transaction.management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.List;

import util.management.Connection_Pool;

public class EnrollmentTransaction {

	public static void enrollStudent(int studentId, int courseId) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();
			c.setAutoCommit(false);

			// Insert into enrollments
			String sql1 = "INSERT INTO enrollments(student_id, course_id, grade) VALUES (?, ?, NULL)";
			PreparedStatement pst1 = c.prepareStatement(sql1);
			pst1.setInt(1, studentId);
			pst1.setInt(2, courseId);
			pst1.executeUpdate();

			// Deduct course credits
			String sql2 = "UPDATE courses SET credits = credits - 1 WHERE course_id=?";
			PreparedStatement pst2 = c.prepareStatement(sql2);
			pst2.setInt(1, courseId);
			pst2.executeUpdate();

			c.commit();

			System.out.println("Enrollment Successful");

		} catch (SQLException e) {

			try {
				if (c != null) {
					c.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			System.out.println("Enrollment Failed. Rolled Back.");
			e.printStackTrace();

		} finally {
			Connection_Pool.put(c);
		}
	}

	public static void enrollMultipleCourses(int studentId, List<Integer> courseIds) {

		Connection c = null;

		try {
			c = Connection_Pool.receive();
			c.setAutoCommit(false);

			for (int courseId : courseIds) {

				Savepoint sp = c.setSavepoint();

				try {

					String sql1 = "INSERT INTO enrollments VALUES (?, ?, NULL)";
					PreparedStatement pst1 = c.prepareStatement(sql1);
					pst1.setInt(1, studentId);
					pst1.setInt(2, courseId);
					pst1.executeUpdate();

					String sql2 = "UPDATE courses SET credits = credits - 1 WHERE course_id=?";
					PreparedStatement pst2 = c.prepareStatement(sql2);
					pst2.setInt(1, courseId);
					pst2.executeUpdate();

					System.out.println("Enrolled in course: " + courseId);

				} catch (SQLException e) {

					c.rollback(sp);
					System.out.println("Failed for course: " + courseId);
				}
			}

			c.commit();

			System.out.println("Transaction Completed");

		} catch (SQLException e) {

			try {
				if (c != null) {
					c.rollback();
				}
			} catch (SQLException ex) {
				ex.printStackTrace();
			}

			e.printStackTrace();

		} finally {
			Connection_Pool.put(c);
		}
	}

}
