package com.mydata.www;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MyjdbcPart2 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/rooman";
		String un = "root";
		String pass = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded successfully");

			Connection con = DriverManager.getConnection(url, un, pass);
			System.out.println("Connection established succesfully");
			
			Statement stmt = con.createStatement();
			String query1="insert into stu(`id`,`name`,`college`,`degree`)values(1,'abc','svit','Btech')";
			String query2="insert into stu(`id`,`name`,`college`,`degree`)values(2,'def','smit','MCA')";
			String query3="insert into stu(`id`,`name`,`college`,`degree`)values(3,'ghi','sjbit','Btech')";
			String query4="insert into stu(`id`,`name`,`college`,`degree`)values(4,'jkl','ssit','MCA')";
			
			stmt.addBatch(query1);
			stmt.addBatch(query2);
			stmt.addBatch(query3);
			stmt.addBatch(query4);
			stmt.executeBatch();
			
			String op="select * from stu";
			ResultSet rs = stmt.executeQuery(op);
			while(rs.next()==true) {
				System.out.println(rs.getInt(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getString(4));
			}
			

		}

		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

