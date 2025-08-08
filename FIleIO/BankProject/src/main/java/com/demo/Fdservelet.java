package com.demo;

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

/**
 * Servlet implementation class Fdservelet
 */
@WebServlet("/Fdservelet")
public class Fdservelet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Fdservelet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int accountNo = Integer.parseInt(request.getParameter("inputaccountNo"));
        int fdAmount = Integer.parseInt(request.getParameter("fdAmount"));
        int tenure = Integer.parseInt(request.getParameter("tenure"));
        double interestRate = Double.parseDouble(request.getParameter("interestRate"));

        Connection con = null;
        PreparedStatement pstmtInsertFD = null;
        PreparedStatement pstmtUpdateBalance = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/advjavadec24", "root", "system123");

            
            String sqlInsertFD = "INSERT INTO fixed_deposit (account_no, fd_amount, tenure_months, interest_rate) VALUES (?, ?, ?, ?)";
            pstmtInsertFD = con.prepareStatement(sqlInsertFD);
            pstmtInsertFD.setInt(1, accountNo);
            pstmtInsertFD.setInt(2, fdAmount);
            pstmtInsertFD.setInt(3, tenure);
            pstmtInsertFD.setDouble(4, interestRate);
            int rowsInserted = pstmtInsertFD.executeUpdate();

            
            String sqlUpdateBalance = "UPDATE bankaccount SET amount = amount - ? WHERE accountNo = ?";
            pstmtUpdateBalance = con.prepareStatement(sqlUpdateBalance);
            pstmtUpdateBalance.setInt(1, fdAmount);
            pstmtUpdateBalance.setInt(2, accountNo);
            int rowsUpdated = pstmtUpdateBalance.executeUpdate();

            if (rowsInserted > 0 && rowsUpdated > 0) {
                out.println("<h3 style='color:green;'>Fixed Deposit created successfully! Amount deducted from your bank account.</h3>");
                out.println("<a href='index.html'>Back to Home</a>");
            } else {
                out.println("<h3 style='color:red;'>Error creating Fixed Deposit or updating balance. Please try again.</h3>");
            }

        } catch (Exception e) {
            e.printStackTrace(out);
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        } 
             
    }

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
