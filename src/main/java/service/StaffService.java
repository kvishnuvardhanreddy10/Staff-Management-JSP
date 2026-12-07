package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.StaffRegistrationModel;


public class StaffService {
	
	String insert="insert into staffdetails(staffid,staffname,staffrole,staffpassword,staffemail)"
			+ "value(?,?,?,?,?)";
	DBConnection calldb=new DBConnection();
	Connection conn=calldb.dbconnection();
	public String staffRegisterLogic(StaffRegistrationModel staffRegistrationModel) {
		String result=null;
		try {
			PreparedStatement ps=conn.prepareStatement(insert);
			ps.setLong(1, staffRegistrationModel.getStaffId());
			ps.setString(2, staffRegistrationModel.getStaffName());
			ps.setString(3, staffRegistrationModel.getRole());
			ps.setString(4,staffRegistrationModel.getPassword());
			ps.setString(5, staffRegistrationModel.getEmail());
			   int row = ps.executeUpdate();
			   
			   if(row==1) {
				   System.out.println("Staff register successfull");
				   result="Staff register successfull";
				   
			   }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
			result=e.getMessage();
		}
		return result;
	}
	
	String login="select * from staffdetails where staffid =? and staffpassword=?";

	public String loginLogic(StaffRegistrationModel staffRegistrationModel) {
		String response=null;
		try {
			PreparedStatement ps= conn.prepareStatement(login);
			ps.setLong(1, staffRegistrationModel.getStaffId());
			ps.setString(2, staffRegistrationModel.getPassword());
			ResultSet rs = ps.executeQuery();

		if(rs.next())//1 row  
		{
			response="login successfull";
		}else {
			response="login failed";
		}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		   response=e.getMessage();
		}
		
	return response;
	
	}

}
