package HospitalJdbcProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManegementSystem {
	private static final String url="jdbc:mysql://localhost:3306/hospital";
	private static final String username="root";
    private static final String password="system123";
    public static void main(String [] args) {
    	
    	try {
    	    Class.forName("com.mysql.cj.jdbc.Driver");
    	} catch (ClassNotFoundException e) {
    	    e.printStackTrace();
    	}
         
    	Scanner scanner=new Scanner(System.in);
    	try {
    		Connection connection=DriverManager.getConnection(url,username,password);
    		Patient patient=new Patient(connection,scanner);
    		Doctor doctor=new Doctor(connection);
    		while(true) {
    			System.out.println("Hospital Manegement System");
    			System.out.println("1. Add patient");
    			System.out.println("2. view patient");
    			System.out.println("3. view Doctors");
    			System.out.println("4. Book appointment");
    			System.out.println("5.Exit");
    			System.out.println("enter your choice");
    			int ch=scanner.nextInt();
    			switch(ch) {
    			case 1:
    				patient.addPatient();
    				System.out.println();
    				break;
    			case 2:
    				patient.viewPatient();
    				System.out.println();
    				break;
    			case 3:
    				doctor.viewDoctors();
    				System.out.println();
    				break;
    			case 4:
    				bookAppointment(patient,doctor,connection,scanner);
    				System.out.println();
    				break;
    			case 5:
    				System.out.println("Exit susssefully");
    				return;
    			default:
    				System.out.print("enter valid choice");
    				
    				
    			
    			
    			
    			
    			}
    		}
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
    } 
    
    public static void bookAppointment(Patient patient,Doctor doctor, Connection connection,Scanner scanner) {
    	System.out.println("enter patient id :");
    	int patientId=scanner.nextInt();   
    	System.out.println("enter Doctore id :");
    	int DoctorId=scanner.nextInt();   
    	System.out.println("enter appontment date (YYYY-MM-DD):");
    	String appointmentDate=scanner.next(); 
    	if(patient.getPatientById(patientId)&& doctor.getDoctorById(DoctorId)) {
    		if(checkDoctorAvalability(DoctorId,appointmentDate,connection)) {
    			String appontmentQuery="insert into appointments(patient_id,doctor_id, appointment_date) values( ?, ?, ?)";
    			try {
    				PreparedStatement preparedStatement=connection.prepareStatement(appontmentQuery);
    				preparedStatement.setInt(1,patientId);
    				preparedStatement.setInt(2,DoctorId);
    				preparedStatement.setString(3,appointmentDate);
    				int rows=preparedStatement.executeUpdate();
    				if(rows>0) {
    					System.out.println("Appointment Booked");
    				}else{
    					System.out.println("Appointment Booked");
    				}
    			}catch(SQLException e) {
    				e.printStackTrace();
    			}
    		}else {
    			System.out.println("doctor not avaliable ");
    		}
    		
    	}else {
    		System.out.println("Either doctore or patient does't avalable ");
    	}
    }
    public static boolean  checkDoctorAvalability(int DoctorId,String appointmentDate,Connection connection) {
    	String querry ="select count(*) from appointments where doctor_id=? and appointment_date=?";
    	try {
    	PreparedStatement preparedStatement=connection.prepareStatement(querry);
    	preparedStatement.setInt(1, DoctorId);
    	preparedStatement.setString(2, appointmentDate);
    	ResultSet resultSet=preparedStatement.executeQuery();
    	if(resultSet.next()) {
    		int count=resultSet.getInt(1);
    		if(count==0) {
    			return true;
    		}else {
    			return false;
    		}
    	}
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
		return false;
    }
}
