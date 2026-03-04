package databaseoperations;

import java.util.Scanner;

import database_managment.Courses;

public class Course_InsertUpdateDeleteFetch {
	static Scanner sc = new Scanner(System.in);

	public static void Course_InsertExecution() {
		System.out.println(
				"Enter how many data you want to enter \n 1.for single data Insertion \n 2.for multiple Insertion ");
		int choice = sc.nextInt();
		switch (choice) {
		case 1:
			System.out.print("Enter ID: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Credits: ");
			int credits = sc.nextInt();

			Courses.insertCourse(id, name, credits);
			break;

		case 2:
			System.out.print("How many students? ");
			int count = sc.nextInt();
			for (int i = 0; i < count; i++) {
				System.out.print("Enter ID: ");
				int id1 = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Name: ");
				String name1 = sc.nextLine();

				System.out.print("Enter Credits: ");
				int credits1 = sc.nextInt();

				Courses.insertCourse(id1, name1, credits1);

			}
			break;

		default:
			System.out.println("select proper choice,wrong choice");

		}

	}
	public static void Course_updateExecution() {
		System.out.println("1.Update name");
		System.out.println("2.Update credits");
		System.out.println("3.Updtae name and credits");
		
		System.out.println("select the choice:");
		int choice=sc.nextInt();
		sc.nextLine();

	    System.out.print("Enter ID: ");
	    int id = sc.nextInt();
	    sc.nextLine();
	    String name=null;
	    int credits=0;
	    switch(choice) {
	    case 1:
	    	System.out.println("Enter the name");
	    	name=sc.next();
	    	break;
	    case 2:
	    	System.out.println("Enter the credits");
	    	credits=sc.nextInt();
	    	break;
	    case 3:
	    	System.out.println("Enter the name");
	    	name=sc.next();
	    	System.out.println("ENter the credits");
	    	credits=sc.nextInt();
	    	break;
	    default:System.out.println("Select proper choice");
	    }
		Courses.updateCourse(id, name, credits, choice);
	}
	
	public static void Course_deleteExecution(){
		System.out.println("Enter the Id you want to delete");
		int id=sc.nextInt();
		Courses.deleteCourse(id);
		
	}
	public static void Course_FetchExecution() {

	    System.out.println("1. Fetch All Coursess");
	    System.out.println("2. Fetch Course By ID");

	    int choice = sc.nextInt();

	    switch (choice) {

	        case 1:
	            Courses.fetchAllCourses();
	            break;

	        case 2:
	            System.out.print("Enter ID: ");
	            int id = sc.nextInt();
	            Courses.fetchCourseById(id);
	            break;

	        default:
	            System.out.println("Invalid choice");
	    }
	   
	}

}
