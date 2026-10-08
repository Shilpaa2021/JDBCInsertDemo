package in.sp.test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
class InsertDemo {

	public static void main(String[] args)  throws 	Exception {
		// TODO Auto-generated method 
              Connection con;
              String url = "jdbc:mysql://localhost:3306/jdbc_db";
              String userName = "root";
              String password = "Mycareerinjava@2026";
              PreparedStatement ps;
                 Class.forName("com.mysql.cj.jdbc.Driver");
                 System.out.println("Driver Class loaded successfully.....");
                 con = DriverManager.getConnection(url,userName,password);
                 System.out.println("Connection Successfull.....");
                 
                 ps  = con.prepareStatement("Insert Into register values (?,?,?,?,?)");
                 
                 ps.setString(1,"Dinesh");
                 ps.setString(2, "dinesh123@gmail.com");
                 ps.setString(3, "dinu");
                 ps.setString(4, "male");
                 ps.setString(5, "delhi");
                 
                 		
              
                 int i = ps.executeUpdate();
                 
                 if (i > 0) {
                	 System.out.println("data inserted successfully....");
                 } else {
                	 System.out.println("Failed to insert data in database.....");
                 }
                 con.close();
	} 
	}


