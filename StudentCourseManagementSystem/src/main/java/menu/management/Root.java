package menu.management;

import java.util.Scanner;

import databaseoperations.Course_InsertUpdateDeleteFetch;
import databaseoperations.Enrolllment_InsertUpdateDeleteFetch;
import databaseoperations.Student_InsertUpdateDeleteFetch;



	

	
	public class Root {
		public static void Student_Operations() {

			Scanner sc = new Scanner(System.in);
			System.out.println("These are the operations you can  do on Student database");

			System.out.println("1.To Inserting Students");
			System.out.println("2.To Update the student details");
			System.out.println("3.To Delete the student records");
			System.out.println("4.To fetch the student details");
			System.out.println("Select what do you want to perform ?");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				Student_InsertUpdateDeleteFetch.Student_InsertExecution();
				break;
			case 2:
				Student_InsertUpdateDeleteFetch.Student_UpdateExecution();
				break;
			case 3:
				Student_InsertUpdateDeleteFetch.Student_deleteExecution();
				break;
			case 4:
				Student_InsertUpdateDeleteFetch.Student_FetchExecution();
				break;
			default:
				System.out.println("Select Proper choice ,you selected wrong choice");

			}
			sc.close();
		}

		public static void Course_Operations() {

			Scanner sc = new Scanner(System.in);
			System.out.println("These are the operations you can  do on Course database");

			System.out.println("1.To Inserting Coursess");
			System.out.println("2.To Update the Course details");
			System.out.println("3.To Delete the Course records");
			System.out.println("4.To fetch the Course details");
			System.out.println("Select what do you want to perform ?");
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
				Course_InsertUpdateDeleteFetch.Course_FetchExecution();
				break;
			default:
				System.out.println("Select Proper choice ,you selected wrong choice");

			}
			sc.close();
		}

		public static void ENrollment_Operations() {
			Scanner sc = new Scanner(System.in);
			System.out.println("1. Insert Enrollment");
			System.out.println("2. Update Grade");
			System.out.println("3. Delete Enrollment");
			System.out.println("4. Fetch Student Enrollments");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:

				Enrolllment_InsertUpdateDeleteFetch.Enrollment_InsertExecution();
				break;

			case 2:
				Enrolllment_InsertUpdateDeleteFetch.Enrollment_UpdateExecution();

				break;

			case 3:

				Enrolllment_InsertUpdateDeleteFetch.Enrollment_DeleteExecution();
				break;

			case 4:
				Enrolllment_InsertUpdateDeleteFetch.Enrollment_FetchExecution();

				break;

			default:
				System.out.println("Invalid choice");
			}
			
		}



	}
	


