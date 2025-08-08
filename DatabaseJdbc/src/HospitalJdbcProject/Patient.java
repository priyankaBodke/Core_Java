package HospitalJdbcProject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
  private Connection connection;
  private Scanner scanner;
  public Patient(Connection connection,Scanner scanner) {
	  this.connection=connection;
	  this.scanner=scanner;  
  }
  public void addPatient() {
	  scanner.nextLine();
	  System.out.println("enter patient Name :");
	  String name = scanner.nextLine();
	  //String name=scanner.next();
	  System.out.println("enter patient Age:");
	  //int age=scanner.nextInt();
	  int age = Integer.parseInt(scanner.nextLine());

	  System.out.println("enter patient Gender :");
	  String gender=scanner.next();
	  try {
		  String query="insert into patients(name,age,gender)values(?,?,?)";
		  PreparedStatement preparedStatement=connection.prepareStatement(query);
		  preparedStatement.setString(1,name);
		  preparedStatement.setInt(2,age);
		  preparedStatement.setString(3,gender);
		  
		  int rows=preparedStatement.executeUpdate();
		  if(rows>0) {
			  System.out.println("Patitent Addes Succefully !!");
		  }else {
			  System.out.println("Failed to add patient!!!");
		  }
	  }catch(SQLException e) {
		  e.printStackTrace();
	  }
  }
  public void viewPatient() {
	  String query="Select * from patients";
	  try {
		  PreparedStatement preparedStatement=connection.prepareStatement(query);
		  ResultSet resultSet=preparedStatement.executeQuery();
		  System.out.println("Patients : ");
		  System.out.println("+----------+----------------+--------+--------+");
		  System.out.println("|Patient Id | Name           |Age    | gender  ");
		  System.out.println("+----------+----------------+--------+--------+");
		  while(resultSet.next()) {
			  int id=resultSet.getInt("id");
			  String name=resultSet.getString("name");
			  int age=resultSet.getInt("age");
			  String gender=resultSet.getString("gender");
			  
			  System.out.printf("| %-9d | %-14s | %-17s |\n ",id,name,age,gender);
			  System.out.println("+----------+----------------+--------+--------+");
			  
			  
		  }
	  }catch(SQLException e) {
		  e.printStackTrace();
	  }
  }
  public boolean getPatientById(int id) {
	  String query ="select * from patients where id=?";
	  try {
		  PreparedStatement preparedStatement=connection.prepareStatement(query);
		  preparedStatement.setInt(1,id);
		  ResultSet resultSet=preparedStatement.executeQuery();
		  if(resultSet.next()) {
			  return true;
		  }else{
			  
		      return false;
		  }
	  }catch(SQLException e) {
		  e.printStackTrace();
	  }
	return false;
	
  }
}
