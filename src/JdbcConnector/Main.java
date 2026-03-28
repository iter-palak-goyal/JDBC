package JdbcConnector;

import java.sql.*;

public class Main {
	private static final String url = "jdbc:mysql://localhost:3306/JDBC";
	private static final String username = "root";
	private static final String password = "Palak.1505";
	public static void main(String[] args) {
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
			 
		}
		
		// USING STATEMENTS
		
//		try {
//			Connection connection = DriverManager.getConnection(url, username, password);
//			Statement statement = connection.createStatement();
//			
//		    RETRIVAL
//			String query = "SELECT * FROM Students";
//			ResultSet resultSet = statement.executeQuery(query);
//			while(resultSet.next()) {
//				int id = resultSet.getInt("id");
//				String name = resultSet.getString("name");
//				int age = resultSet.getInt("age");
//				double marks = resultSet.getDouble("marks");
//				System.out.println("Id: " + id);
//				System.out.println("Name: " + name);
//				System.out.println("Age: " + age);
//				System.out.println("Marks: " + marks);
//			}
			
			
			//INSERTION
//			String query = String.format("INSERT INTO Students(name, age, marks) VALUES('%s', %d, %f)", "PalakG", 55, 99);
//			int rowsAffected = statement.executeUpdate(query);
//			if(rowsAffected > 0) {
//				System.out.println("Data inserted successfully!!");
//			}
//			else {
//				System.out.println("Data not inserted!!");
//			}
			
			
			//UPDATE
//			String query = String.format("UPDATE Students SET marks = %f WHERE id = %d", 98.9, 2);
//			int rowsAffected = statement.executeUpdate(query);
//			if(rowsAffected > 0) {
//				System.out.println("Data updated successfully!!");
//			}
//			else {
//				System.out.println("Data not updated!!");
//			}
			
			
			//DELETION
//			String query = String.format("DELETE FROM Students WHERE id = 2");
//			int rowsAffected = statement.executeUpdate(query);
//			if(rowsAffected > 0) {
//				System.out.println("Data deleted successfully!!");
//			}
//			else {
//				System.out.println("Data not deleted!!");
//			}
			
//		}
//		catch(SQLException e) {
//			System.out.println(e.getMessage());
//		}
		
		
		
		//USING PREPAREDSTATEMENTS
		try {
		Connection connection = DriverManager.getConnection(url, username, password);
		
		//INSERTION
//		String query = "INSERT INTO Students(name, age, marks) VALUES(?, ?, ?)";
//		PreparedStatement pS = connection.prepareStatement(query);
//		pS.setString(1, "Anikta");
//		pS.setInt(2, 66);
//		pS.setDouble(3, 80);
//		int rowsAffected = pS.executeUpdate();
//		if(rowsAffected > 0) {
//			System.out.println("Data Inserted successfully!!");
//		}
//		else {
//			System.out.println("Data not Inserted!!");
//		}
		
		
		//RETRIVAL
//		String query = "SELECT * FROM Students WHERE id = ?";
//		PreparedStatement pS = connection.prepareStatement(query);
//		pS.setInt(1,3);
//		ResultSet resultSet = pS.executeQuery();
//		if(resultSet.next()) {
//			int id = resultSet.getInt("id");
//			String name = resultSet.getString("name");
//			int age = resultSet.getInt("age");
//			double marks = resultSet.getDouble("marks");
//			System.out.println("Id: " + id);
//			System.out.println("Name: " + name);
//			System.out.println("Age: " + age);
//			System.out.println("Marks: " + marks);
//		}
//		else {
//			System.out.println("Data not found");
//		}
//		}
//		
		
	
		
		
		//UPDATE
//		String query = "UPDATE Students set marks = ? WHERE id = ?";
//		PreparedStatement pS = connection.prepareStatement(query);
//		pS.setDouble(1, 99.6);
//		pS.setInt(2, 3);
//		int rowsAffected = pS.executeUpdate();
//		if(rowsAffected > 0) {
//			System.out.println("Data Updated successfully!!");
//		}
//		else {
//			System.out.println("Data not Updated!!");
//		}
//		}
		
		//DELETION
		String query = "DELETE FROM Students WHERE id = ?";
		PreparedStatement pS = connection.prepareStatement(query);
		pS.setInt(1, 3);
		int rowsAffected = pS.executeUpdate();
		if(rowsAffected > 0) {
			System.out.println("Data deleted successfully!!");
		}
		else {
			System.out.println("Data not deleted!!");
		}
		
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
		
}
