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
import java.sql.ResultSet;

/**
 * Servlet implementation class DepositeServlet
 */
@WebServlet("/DepositeServlet")
public class DepositeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DepositeServlet() {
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

        String accountNumber = request.getParameter("inputaccountNo");
        double amount = 0;

        try {
            amount = Double.parseDouble(request.getParameter("inputamount"));
        } catch (NumberFormatException e) {
            out.println("<h3>Invalid amount entered</h3>");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/advjavadec24", 
                "root", 
                "system123"
            );

            PreparedStatement stmt = conn.prepareStatement(
                "SELECT amount FROM bankaccount WHERE accountNo = ?"
            );
            stmt.setString(1, accountNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("amount");
                double newBalance = balance + amount;  // add deposit amount

                PreparedStatement updateStmt = conn.prepareStatement(
                    "UPDATE bankaccount SET amount = ? WHERE accountNo = ?"
                );
                updateStmt.setDouble(1, newBalance);
                updateStmt.setString(2, accountNumber);
                updateStmt.executeUpdate();

                out.println("<h3>Deposit successful. New balance: " + newBalance + "</h3>");
                out.println("<br><a href='index.html'>Back to Home</a>");
            } else {
                out.println("<h3>Account not found!</h3>");
                out.println("<br><a href='index.html'>Back to Home</a>");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            out.println("<br><a href='index.html'>Back to Home</a>");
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
