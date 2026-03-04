package databaseoperations;

import java.util.List;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Scanner;

import database_managment.Student;

public class Student_InsertUpdateDeleteFetch {
	static Scanner sc = new Scanner(System.in);
	public static void Student_InsertExecution() {
		System.out.println(
				"Enter how many data you want to enter \n 1.for single data Inertion \n 2.for multiple Insertion ");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.print("Enter ID: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Email: ");
			String email = sc.next();

			System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
			String dobString = sc.next();
			Date dob = Date.valueOf(dobString); // Converts String to java.sql.Date

			Student.insertStudent(id, name, email, dob);
			break;

		case 2:
			System.out.print("How many students? ");
		    int count = sc.nextInt();

		    List<Object[]> list = new ArrayList<>();

		    for (int i = 0; i < count; i++) {

		        System.out.print("Enter ID: ");
		        int id1 = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Name: ");
		        String name1 = sc.nextLine();

		        System.out.print("Enter Email: ");
		        String email1 = sc.next();

		        System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
		        String dobString1 = sc.next();
		        Date dob1 = Date.valueOf(dobString1);

		        list.add(new Object[]{id1, name1, email1, dob1});
		    }

		    Student.insertStudentBatch(list);
		    break;
			
			default:System.out.println("select proper choice");

		}

	}
	
	public static void Student_UpdateExecution() {

	    System.out.println("Choose Update Option:");
	    System.out.println("1. Update Name");
	    System.out.println("2. Update Email");
	    System.out.println("3. Update DOB");
	    System.out.println("4. Update Name & Email");
	    System.out.println("5. Update Name & DOB");
	    System.out.println("6. Update Email & DOB");
	    System.out.println("7. Update Name, Email & DOB");

	    int choice = sc.nextInt();
	    sc.nextLine();

	    System.out.print("Enter ID: ");
	    int id = sc.nextInt();
	    sc.nextLine();

	    String name = null;
	    String email = null;
	    Date dob = null;

	    switch (choice) {

	        case 1:
	            System.out.print("Enter New Name: ");
	            name = sc.nextLine();
	            break;

	        case 2:
	            System.out.print("Enter New Email: ");
	            email = sc.nextLine();
	            break;

	        case 3:
	            System.out.print("Enter New DOB (YYYY-MM-DD): ");
	            dob = Date.valueOf(sc.next());
	            break;

	        case 4:
	            System.out.print("Enter New Name: ");
	            name = sc.nextLine();
	            System.out.print("Enter New Email: ");
	            email = sc.nextLine();
	            break;

	        case 5:
	            System.out.print("Enter New Name: ");
	            name = sc.nextLine();
	            System.out.print("Enter New DOB (YYYY-MM-DD): ");
	            dob = Date.valueOf(sc.next());
	            break;

	        case 6:
	            System.out.print("Enter New Email: ");
	            email = sc.nextLine();
	            System.out.print("Enter New DOB (YYYY-MM-DD): ");
	            dob = Date.valueOf(sc.next());
	            break;

	        case 7:
	            System.out.print("Enter New Name: ");
	            name = sc.nextLine();
	            System.out.print("Enter New Email: ");
	            email = sc.nextLine();
	            System.out.print("Enter New DOB (YYYY-MM-DD): ");
	            dob = Date.valueOf(sc.next());
	            break;

	        default:
	            System.out.println("Invalid choice");
	            return;
	    }

	    Student.updateStudent(id, name, email, dob, choice);
	}
	
	public static void Student_deleteExecution(){
		System.out.println("Enter the Id you want to delete");
		int id=sc.nextInt();
		Student.deleteStudent(id);
		
	}
	public static void Student_FetchExecution() {

	    System.out.println("1. Fetch All Students");
	    System.out.println("2. Fetch Student By ID");

	    int choice = sc.nextInt();

	    switch (choice) {

	        case 1:
	            Student.fetchAllStudents();
	            break;

	        case 2:
	            System.out.print("Enter ID: ");
	            int id = sc.nextInt();
	            Student.fetchStudentById(id);
	            break;

	        default:
	            System.out.println("Invalid choice");
	    }
	}
	

}
