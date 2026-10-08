package in.sp.update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Update {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
                     String url = "jdbc:mysql://localhost:3306/jdbc_db";
                     String userName = "root";
                     String password = "Mycareerinjava@2026";
                     Connection con ;
                     PreparedStatement ps;
                     
                     Class.forName("com.mysql.cj.jdbc.Driver");
                     System.out.println("Successfully loaded...");
                     
                     con = DriverManager.getConnection(url,userName,password);
                     System.out.println("Connection Successfull.....");
                     
                    ps =  con.prepareStatement ("update register set city = ? where email = ?");
                    
                    ps.setString(1,"Mumbai");
                    ps.setString(2, "asha123@gmail.com");
                    
                    int i = ps.executeUpdate();
                    
                    if (i > 0) {
                    	System.out.println("updated successfully.....");
                    } else {
                    	System.out.println("updation failed.....");
                    }
                     con.close();                     
	}
}
