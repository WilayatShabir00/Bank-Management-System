import java.sql.*;

public class Conn {
   
    Connection c;
    Statement s;
    
    Conn(){
        
        try{
            // five steps for connecting to database 
            //1, Register the Driver
            //Class.forName(com.mysql.cj.jdbc.Driver);

            //2. creating Connection
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","wilayat12@#");

            //3. creating Statement
            s = c.createStatement();
            //4. execute query
            //5. close connection

        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
