package com.jspiders.hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Doctor 
{
	private Connection connection;//nonstatic or global variable 
	public Doctor(Connection connection) //local variable
	{
		this.connection=connection;
	}
	
	//Methods for view doctors
	public void viewDoctor() {
		String query = "SELECT * FROM DOCTOR";
		try {
			PreparedStatement psmt = connection.prepareStatement(query);
			ResultSet rs = psmt.executeQuery();
			System.out.println("+------------------------------------------------+");
			System.out.println("|Doctor ID | Name       | Speciliazation     |");
			System.out.println("+------------------------------------------------+");
			while(rs.next()){
				int id = rs.getInt("d_id");
				String name = rs.getString("d_name");
				String spc = rs.getString("d_speciliazation");
				System.out.printf("|%-10s|%-18s|%-16s|\n",id,name,spc);
				System.out.println("--------------------------------------");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	//method for view doctors by id
	
	public boolean getDoctorById(int id)
	{
		String query = "SELECT * FROM DOCTOR WHERE ID = ?";
		try {
			PreparedStatement psmt = connection.prepareStatement(query);
			psmt.setInt(1,id);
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
	
	//Method for insert doctor
	public void saveDoctor(int id , String name, String spec) {
		String query ="INSERT INTO DOCTOR(D_ID,D_NAME,D_SPECILIZATION) VALUES(?,?,?)";
		try {
			PreparedStatement psmt = connection.prepareStatement(query);
			psmt.setInt(1, id);
			psmt.setString(2, name);
			psmt.setString(3, spec);
			int count = psmt.executeUpdate();
			if(count>0) {
				System.out.println("insert done...!!!!!");
			}
			else {
				System.out.println("try again");
			}	
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
