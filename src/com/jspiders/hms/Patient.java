package com.jspiders.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Patient 
{
	private Connection connection;
	private Scanner scanner;
	public Patient(Connection connection,Scanner scanner)
	{
		this.connection = connection;
		this.scanner = scanner;
	}
	//Method for adding patients
	public void addPatient() {
		System.out.println("Enter patient name:");
		String name = scanner.next();
		System.out.println("Enter patient age:");
		int age = scanner.nextInt();
		System.out.println("Enter patient gender:");
		String gender = scanner.next();
		try {
			String query = "INSERT INTO PATIENT(P_NAME,P_AGE,P_GENDER) VALUES(?,?,?)";
			PreparedStatement psmt = connection.prepareStatement(query);
			psmt.setString(1, name);
			psmt.setInt(2, age);
			psmt.setString(3, gender);
			int count = psmt.executeUpdate();
			if(count>0) {
				System.out.println("-----------Patient added successfully----------");
			}
			else {
				System.out.println("----------Failed to add patient....!!!!---try again----");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	//Method for view patient
	public void viewPatient(){
		String query = "SELECT * FROM PATIENT";
		
		try {
			PreparedStatement psmt =connection.prepareStatement(query);
			ResultSet rs =  psmt.executeQuery();
			System.out.println("Patients:");
			System.out.println("+--------------------------------------------------------+");
			System.out.println("|Patient id |Patient Name|Patient Age|Patient Gender |");
			System.out.println("+--------------------------------------------------------+");
			while(rs.next()) {
				int id = rs.getInt("p_id");
				String name=rs.getString("p_name");
				int age = rs.getInt("p_age");
				String gender = rs.getString("p_gender");
				System.out.printf("%-10s|%18s|%-8s|%-10s|\n",id,name,age,gender);
				System.out.println("------------------------------------------------------");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	//Method for view patient by id
	public boolean getPatientById(int id) {
		String query = "SELECT * FROM PATIENT WHERE P_ID = ?";
		try {
			PreparedStatement psmt = connection.prepareStatement(query);
			psmt.setInt(1, id);
			ResultSet rs = psmt.executeQuery();
			if(rs.next()) {
				return true;
			}
			else {
				return false;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
