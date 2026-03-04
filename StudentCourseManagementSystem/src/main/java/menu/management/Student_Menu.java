package menu.management;

import java.util.Scanner;

import database_managment.Enrollments;
import databaseoperations.Enrolllment_InsertUpdateDeleteFetch;
import databaseoperations.Student_InsertUpdateDeleteFetch;

public class Student_Menu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Operations Asseccible by student");
		System.out.println("1.Register new student");
		System.out.println("2.Update Student profile");
		System.out.println("3.Enroll in course");
		System.out.println("4.View enrolled Courses");
		System.out.println("5.View Grades");
		System.out.println("6.View GPA");
		System.out.println("Select the option:");
		int choice=sc.nextInt();
		switch(choice){
		case 1:
			Student_InsertUpdateDeleteFetch.Student_InsertExecution();
			break;
		case 2:
			Student_InsertUpdateDeleteFetch.Student_UpdateExecution();
			break;
		case 3:
			Enrolllment_InsertUpdateDeleteFetch.Enrollment_InsertExecution();
			break;
		case 4:
			Enrolllment_InsertUpdateDeleteFetch.Enrollment_FetchExecution();

			break;
		case 5:
			Enrolllment_InsertUpdateDeleteFetch.Enrollment_FetchExecution();

			break;
		case 6:
			System.out.print("Enter Student ID: ");
		    int sid = sc.nextInt();
		    Enrollments.getStudentAverage(sid);
		    break;
		}
		
	}

}
