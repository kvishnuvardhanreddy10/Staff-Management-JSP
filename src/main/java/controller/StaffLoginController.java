package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffRegistrationModel;
import service.StaffService;

@WebServlet("/login")
public class StaffLoginController extends HttpServlet {

	StaffRegistrationModel staffRegistrationModel = new StaffRegistrationModel();
	
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		String id=request.getParameter("id");
		String password= request.getParameter("password");
		
		staffRegistrationModel.setStaffName(id);
		staffRegistrationModel.setPassword(password);
		
		StaffService staffService = new StaffService();
		String	result	=staffService.loginLogic(staffRegistrationModel);

		response.setContentType("text/html");
	PrintWriter out	=response.getWriter();
	out.println("<h1>"+result+"</h1>");
	
	}
}
