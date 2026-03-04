package metadata.management;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import util.management.Connection_Pool;

public class ResultMetadata {
	

	
		public static void fetchAllStudents() {

		    Connection c = null;

		    try {
		        c = Connection_Pool.receive();

		        String sql = "SELECT * FROM students";
		        PreparedStatement pst = c.prepareStatement(sql);
		        ResultSet rs = pst.executeQuery();

		    
		        ResultSetMetaData meta = rs.getMetaData();

		        int columnCount = meta.getColumnCount();

		        // Print column names
		        for (int i = 1; i <= columnCount; i++) {
		            System.out.print(meta.getColumnName(i) + "\t");
		        }
		        System.out.println();
		        System.out.println("-----------------------------------");

		        // Print rows
		        while (rs.next()) {
		            for (int i = 1; i <= columnCount; i++) {
		                System.out.print(rs.getString(i) + "\t");
		            }
		            System.out.println();
		        }

		        rs.close();
		        pst.close();

		    } catch (SQLException e) {
		        e.printStackTrace();
		    } finally {
		        Connection_Pool.put(c);
		    }
		}

	}
	
	


