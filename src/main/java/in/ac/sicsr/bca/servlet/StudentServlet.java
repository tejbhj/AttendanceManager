package in.ac.sicsr.bca.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
	private static Connection connection = null;

	
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		PrintWriter out= response.getWriter();
		
		String id= request.getParameter("id");
		out.print("GoodMorning:: "+ id);
		
		try {
			openConnection();
			String address = readData();
			out.print("   address::  "+ address);
		} catch(Exception e) {
			e.printStackTrace();

		}
		finally {
			try {
				closeConnection();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	private static void openConnection() throws SQLException, ClassNotFoundException {
		String url = "jdbc:mariadb://localhost:3308/svims_db";
		String userName = "root";
		String pwd = "Yuvika@123";
		System.out.println("Connecting to DB");
		Class.forName("org.mariadb.jdbc.Driver");
		connection = DriverManager.getConnection(url, userName, pwd);

		System.out.println("Connection valid:  " + connection.isValid(5));
	}

	private static String readData() throws SQLException {
		String query = "SELECT STUDENT_NAME, STUDENT_ADDRESS FROM STUDENTS ORDER BY STUDENT_NAME DESC";

		PreparedStatement preparedStatement = connection.prepareStatement(query);
		ResultSet rs = preparedStatement.executeQuery();
		String address = null;
		while (rs.next()) {
			String name = rs.getString(1);
			 address = rs.getString(2);
			System.out.println("name : " + name + " address: " + address);
		}
		return address;
	}

	/**
	 * 
	 * @throws SQLException
	 */
	private static void closeConnection() throws SQLException {
		System.out.println("Closing DB connection");
		connection.close();
		System.out.println("Connection valid:  " + connection.isValid(5));
	}

}


