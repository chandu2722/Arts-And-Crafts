package basics;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fname=request.getParameter("firstname");
		String lname=request.getParameter("lastname");
		String email=request.getParameter("email");
		String pwd=request.getParameter("password");

		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","system","admin");
			PreparedStatement pst=con.prepareStatement("insert into digital_registrations values(?,?,?,?)");
			pst.setString(1,fname );
			pst.setString(2,lname );
			pst.setString(3,email );
			pst.setString(4,pwd );
			pst.executeUpdate();
			response.sendRedirect("Login.html");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
