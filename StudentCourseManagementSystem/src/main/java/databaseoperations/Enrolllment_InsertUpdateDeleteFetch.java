package databaseoperations;

import java.util.Scanner;

import database_managment.Enrollments;

public class Enrolllment_InsertUpdateDeleteFetch {
	static Scanner sc=new Scanner(System.in);
	public static void Enrollment_InsertExecution() {
		 System.out.print("Enter Student ID: ");
         int sid = sc.nextInt();
         System.out.print("Enter Course ID: ");
         int cid = sc.nextInt();
         Enrollments.insertEnrollment(sid, cid);
	}
	public static void Enrollment_UpdateExecution() {
		System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();
        System.out.print("Enter Course ID: ");
        int cid = sc.nextInt();
        System.out.print("Enter Grade: ");
        String grade = sc.next();
        Enrollments.updateGrade(sid, cid, grade);
	}
	public static void Enrollment_DeleteExecution()
	{
		 System.out.print("Enter Student ID: ");
         int sid = sc.nextInt();
         System.out.print("Enter Course ID: ");
         int cid = sc.nextInt();
         Enrollments.deleteEnrollment(sid, cid);
	}
	public static void Enrollment_FetchExecution() {
		System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();
        Enrollments.fetchEnrollmentsByStudent(sid);
	}

}
