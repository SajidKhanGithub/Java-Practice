import java.sql.*;
import java.util.*;
import java.io.*;
public class SelectTest{
	public static void main(String args[])throws Exception{
		//register jdbc driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		//establish the connection with database software
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","scott","tiger");
		//create jdbc statement object
		//execute the query and process the resultset
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");
		//print database table records
		while(rs.next()){
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3));
		}
			rs.close();
			st.close();
			con.close();
	}//main

}//close