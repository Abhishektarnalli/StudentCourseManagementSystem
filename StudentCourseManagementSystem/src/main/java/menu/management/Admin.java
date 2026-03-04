package menu.management;

import java.util.Scanner;

import database_managment.Enrollments;
import databaseoperations.Course_InsertUpdateDeleteFetch;
import databaseoperations.Enrolllment_InsertUpdateDeleteFetch;
import databaseoperations.Student_InsertUpdateDeleteFetch;

public class Admin {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Operations Accessible by Admin");
		System.out.println("1.Insert Courses");
		System.out.println("2.Update Courses");
		System.out.println("3.Delete Courses");
		System.out.println("4.View all students");
		System.out.println("5.View all courses");
		System.out.println("6.View all enrollments");
		System.out.println("7.Assign grade");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			Course_InsertUpdateDeleteFetch.Course_InsertExecution();
			break;
		case 2:
			Course_InsertUpdateDeleteFetch.Course_updateExecution();
			break;
		case 3:
			Course_InsertUpdateDeleteFetch.Course_deleteExecution();
			break;
		case 4:
			Student_InsertUpdateDeleteFetch.Student_FetchExecution();
			break;
		case 5:
			Course_InsertUpdateDeleteFetch.Course_FetchExecution();
			break;
		case 6:
			Enrolllment_InsertUpdateDeleteFetch.Enrollment_FetchExecution();

			break;
		case 7:
			 System.out.print("Enter Student ID: ");
			    int sid = sc.nextInt();

			    System.out.print("Enter Course ID: ");
			    int cid = sc.nextInt();

			    System.out.print("Enter Grade: ");
			    String grade = sc.next();

			    Enrollments.assignGrade(sid, cid, grade);
			    break;

		}
		
	}
	

}
