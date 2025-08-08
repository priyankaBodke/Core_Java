package com.demo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


@WebServlet("/BankAccountServlet")
public class BankAccountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public BankAccountServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		  response.setContentType("text/html");
		  // get and store all form data into variables
		  int accountNo = Integer.parseInt(request.getParameter("inputaccountNo"));

		  //int accountNo=Integer.parseInt(request.getParameter("inputaccountNo"));
		  String name = request.getParameter("inputName");
		  String mobile = request.getParameter("inputMobile");
		  String email = request.getParameter("inputEmail4");
		  String adhar = request.getParameter("inputAdhar");
		  String address = request.getParameter("inputAddress");
		  String address2 = request.getParameter("inputAddress2");
		  String city = request.getParameter("inputCity");
		  String state = request.getParameter("inputState");
		  String zip = request.getParameter("inputZip");
		  int amount=Integer.parseInt(request.getParameter("inputamount"));
		  
		  
		  // do this for all other fields
		  
		  
		  // jdbc part
		  try {
		   Class.forName("com.mysql.cj.jdbc.Driver");
		   Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/advjavadec24", "root","system123");
		   PreparedStatement pstmt= con.prepareStatement("insert into bankaccount values(?,?,?,?,?,?,?,?,?,?,?)");
		   pstmt.setInt(1,accountNo );
		   pstmt.setString(2,name );
		   pstmt.setString(3,mobile );
		   pstmt.setString(4,email );
		   pstmt.setString(5,adhar );
		   pstmt.setString(6,address );
		   pstmt.setString(7,address2 );
		   pstmt.setString(8,city);
		   pstmt.setString(9,state );
		   pstmt.setString(10,zip );
		   pstmt.setInt(11,amount );
		   
		   pstmt.executeUpdate();
		   out.println("Your Account is created successfully!!");
		   RequestDispatcher rd = request.getRequestDispatcher("index.html");
		   rd.include(request, response);
		   }
		   catch(Exception e) {
		    System.out.println(e);
		   }
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
