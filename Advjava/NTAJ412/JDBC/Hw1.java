import java.sql.*;
import java.util.*;
import java.io.*;
public class Hw1{
	public static final String query = "SELECT * FROM STUDENT WHERE SNO =";
	private static Scanner sc;
	public static void main(String args[])throws Exception{
		//register jdbc driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		//establish the connection with database software
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","scott","tiger");
		//take sno input from user
		int sno = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the student number");
		sno = sc.nextInt();
		//create statement object
		Statement st = con.createStatement();
		//create query and execute query
		ResultSet rs = st.executeQuery("SELECT * FROM STUDENT WHERE SNO ="+sno);
		//get value from resultset object
		if(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
		}
		else
		{
			System.out.println("No record found");
		}
		rs.close();
		st.close();
		con.close();
	}
}