package metadata.management;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

import util.management.Connection_Pool;

public class DataBase_metadata {
	
		public static void main(String[] args) {
			Connection c=Connection_Pool.receive();
			try {
				DatabaseMetaData d=c.getMetaData();
				System.out.println(d.getDatabaseProductName());
				System.out.println(d.getDatabaseMajorVersion());
				System.out.println(d.getDatabaseProductVersion());
				System.out.println(d.getDriverVersion());
				ResultSet rs=d.getTables(null, null, "%", new String[] { "TABLE" });
				System.out.println("Available Tables:");
	            System.out.println("------------------");

	            while (rs.next()) {
	                System.out.println(rs.getString("TABLE_NAME"));
	            }

			}
			catch(SQLException e) {
				e.printStackTrace();
		}
			 finally {
		            Connection_Pool.put(c);
		        }
		}

	}


