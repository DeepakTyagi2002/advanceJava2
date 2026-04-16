package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class one {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try {
        	Class.forName("oracle.jdbc.driver.OracleDriver");
        	Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Pass123");
        	System.out.println("connect");
        	
        	Statement st=con.createStatement();
        	//String query = "create table student1(id number primary key, name varchar(20))";
        	//st.executeUpdate(query);
        	//System.out.println("table created");
        	
        	String query2 = "insert into student1 values(2,'alex')";
        	st.executeUpdate(query2);
        	System.out.println("inserted data");
        	  String query3 = "insert into student1 values(3,'ram')";
        	st.executeUpdate(query3);
        	System.out.println("inserted data");
        	//	String query4="update student1 set name='ram' where id=3" ;
        	//st.executeUpdate(query4);       	
        	String query5 ="delete from student1 where id=3";
        	int n=st.executeUpdate(query5);
        	System.out.println(n+"rows affected");
        	String query="select * from student1";
        	//st.executeQuery(query);
        	ResultSet rs=st.executeQuery(query);
        	while(rs.next()) {
        		int id=rs.getInt(1);
        		String name=rs.getString("name") ;
        	 System.out.println(id+"  "+name);	
        	}
        	con.close();
        	st.close();
      
        } catch(Exception e) {
        	        	e.printStackTrace();
        }
	}

}