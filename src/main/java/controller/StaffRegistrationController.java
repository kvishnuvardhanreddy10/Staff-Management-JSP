package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StaffRegistrationModel;
import service.StaffService;

@WebServlet("/StaffRegister")
public class StaffRegistrationController extends HttpServlet{

	StaffService staffService = new StaffService();
	
	@Override
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
	int id=	Integer.valueOf(request.getParameter("id")) ; // 1
	String name=request.getParameter("name"); //2
	String role=request.getParameter("role"); //3
	String password=request.getParameter("password"); //4
	String email=request.getParameter("email"); // 5
	StaffRegistrationModel staffRegistrationModel= new StaffRegistrationModel(id, name, role, password, password); //=>constructor
	String result	=staffService.staffRegisterLogic(staffRegistrationModel);
	response.setContentType("text/html"); //=>html page
	PrintWriter out=response.getWriter(); //=>message
	out.println("<h1 style='color:green'>"+result+"</h1>");
	}
}
