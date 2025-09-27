package com.jspiders.hms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class MainOfHMS 
{
	private static final String dburl ="jdbc:mysql://localhost:3306/hms";
	private static final String user ="root";
	private static final String password = "root";
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		Scanner s=new Scanner(System.in);
		try {
			Connection connection = DriverManager.getConnection(dburl,user,password);
			Patient p = new Patient(connection,s);
			Doctor d=new Doctor(connection);
			System.out.println("       welcome      ");
			System.out.println("         to         ");
			while(true) {
				System.out.println("Hospital Management System");
				System.out.println("1:Add Patient \n 2:View Patient \n 3:View Doctors \n 4:Book Appointment \n 5:Exit");
				System.out.println("Enter your choice:");
				int choice = s.nextInt();
				switch(choice) {
				case 1:
					//add patient
					p.addPatient();
					System.out.println();
					break;
				case 2:
					//view patient
					p.viewPatient();
					System.out.println();
					break;
				case 3:
					//view doctor
					d.viewDoctor();
					System.out.println();
					break;
				case 4:
					//book appointment
					bookAppoinment(p,d,connection,s);
					System.out.println();
					break;
				case 5:
					System.out.println("Thank you for using HOSPITAL MANAAGEMENT SYSTEM");
					return;
				default:
						System.out.println("Enter valiid choice...!!!!");
				}
					
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	//method for book appointment
	public static void bookAppoinment(Patient p,Doctor d,Connection con,Scanner s) {
		System.out.println("Enter valid patient id:");
		int p_id = s.nextInt();
		System.out.println("Enter valid Doctor id:");
		int d_id = s.nextInt();
		System.out.println("Enter appoinment date(yyyy-mm-dd):");
		String a_date = s.next();
		if(p.getPatientById(p_id) && d.getDoctorById(d_id)) {
			if(checkDoctorAvailability(d_id,a_date,con)) {
				String appointmentQuery="INSERT INTO APPOINTMENTS(P_ID,D_ID,A_DATE) VALUUES(?,?,?)";
				try {
					PreparedStatement psmt = con.prepareStatement(appointmentQuery);
					psmt.setInt(1, p_id);
					psmt.setInt(2, d_id);
					psmt.setString(3, a_date);
					int count =psmt.executeUpdate();
					if(count>0) {
						System.out.println("------Appointment booked successfully----");
					}
					else {
						System.out.println("------Failed to book appointment-------");
					}
				}
				catch(Exception e) {
					e.printStackTrace();
				}
			}
			else {
				System.out.println("----Doctor not Available on this date-------");
			}
		}
		else {
			System.out.println("-------Either Doctor or Patient doesn't exist!!!!!!--------");
		}
	}
	
	//Method for checking doctor's availability
	public static boolean checkDoctorAvailability(int d_id,String a_date,Connection con) {
		String query ="SELECT COUNT(*) FROM APPOINTMENTS WHERE D_ID = ? AND A_DATE =? ";
		try {
			PreparedStatement psmt = con.prepareStatement(query);
			psmt.setInt(1, d_id);
			psmt.setString(2, a_date);
			ResultSet rs = psmt.executeQuery();
			if(rs.next()) {
				int count = rs.getInt(1);
				if(count == 0) {
					return true;
				}
				else {
					return false;
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
