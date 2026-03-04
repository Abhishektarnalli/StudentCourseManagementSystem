package util.management;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

public class Connection_Pool {
	private static List<Connection> list = new ArrayList<Connection>();
	private static String url_single = "jdbc:postgresql://localhost:5432/studentdb?user=postgres&password=root";
	private static String url = "jdbc:postgresql://localhost:5432/studentdb";
	static String user = "postgres";
	static String password = "root";
	private static final int size = 5;

	public static Connection create() {
		Connection c = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("How do you want to do add driver software\n 1.Loading  \n 2.Registering");
		int choice = sc.nextInt();

		switch (choice) {
		case 1:
			try {
				Class.forName("org.postgresql.Driver");

			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			break;

		case 2:
			try {
				Driver d = new org.postgresql.Driver();
				DriverManager.registerDriver(d);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;

		default:
			System.out.println("Select proper choice");

		}

		System.out.println(
				"How do you want to build connection \n 1.Using Three Strings \n 2.Using 1 Strings \n 3.Using 1string and 1 property");
		int con_choice = sc.nextInt();
		switch (con_choice) {
		case 1:
			try {
				c = DriverManager.getConnection(url, user, password);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;

		case 2:
			try {
				c = DriverManager.getConnection(url_single);
			} catch (SQLException e) {
				e.printStackTrace();
			}
			break;
		case 3:

			try {
				FileInputStream file = new FileInputStream("pro.properties");
				Properties p = new Properties();
				p.load(file);
				c = DriverManager.getConnection(url, p);

			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();

			} catch (SQLException e) {
				e.printStackTrace();
			}

			break;

		default:
			System.out.println("wrong value");

		}

		return c;

	}

	public static Connection receive() {
		Connection c = null;
		if (!list.isEmpty()) {
			c = list.remove(0);
		} else {
			c = create();
		}
		return c;
	}

	public static void put(Connection c) {
		if (list.size() <= size) {
			list.add(c);
		} else {
			try {
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

}
