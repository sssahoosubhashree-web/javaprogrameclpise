package com.mydata.www;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MyJdbcPart1 {

	public static void main(String[] args) {

		String url = "jdbc:mysql://localhost:3306/rooman";
		String un = "root";
		String pass = "1234";

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded");
			Connection con = DriverManager.getConnection(url, un, pass);
			System.out.println("Connection establised");

			Statement stmt = con.createStatement();
			String query = "insert into stu(`id`,`name`,`college`,`degree`) values(107,'sum','iym','mtech');";
			stmt.execute(query);

			String query1 = "select * from stu";
			ResultSet res = stmt.executeQuery(query1);

			ResultSetMetaData metaData = res.getMetaData();
			System.out.println();
			System.out.println();
			System.out.println();

			System.out.println(metaData.getColumnCount());
			System.out.println();
			for (int i = 1; i <= metaData.getColumnCount(); i++) {
				System.out.println(metaData.getColumnName(i) + " " + metaData.getColumnTypeName(i));
			}
			while (res.next() == true) {
				System.out.println(
						res.getInt(1) + "  " + res.getString(2) + "  " + res.getString(3) + "  " + res.getString(4));
			}

		} catch (ClassNotFoundException e) {

			System.out.println("Driver not loaded");
		} catch (SQLException e) {
			System.out.println("connection not established");
		}

	}

}
