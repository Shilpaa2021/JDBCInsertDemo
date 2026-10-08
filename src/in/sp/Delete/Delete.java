package in.sp.Delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Delete {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		  String url = "jdbc:mysql://localhost:3306/jdbc_db";
		  String userName = "root";
		  String password = "Mycareerinjava@2026";
		  Connection con;
		  PreparedStatement ps;
		  
		  Class.forName("com.mysql.cj.jdbc.Driver");
		  System.out.println("Loaded successfully....");
		  
		  con = DriverManager.getConnection(url,userName,password);
		  System.out.println("Connection successfull....");
		  
		  ps = con.prepareStatement("delete from register where email = ?");
		  
		  ps.setString(1, "dinesh123@gmail.com");
		  
		 int i =  ps.executeUpdate();
		 
		 if (i > 0) {
			 System.out.println("deletion successfull.....");
		 } else {
			 System.out.println("deletion failed.....");
		 }
		 con.close();

	}

}
