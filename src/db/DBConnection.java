package db;
import java.sql.Connection;
import java.sql.DriverManager;
 public class DBConnection{
     private static final String url= "jdbc:mysql://localhost";
     private static final String USER= "";
     private static final String password = "";
     public static Connection getConnection(){
         Connection con=null;
         try {

             Class.forName("com.mysql.cj.jdbc.Driver");
             con = DriverManager.getConnection("jdbc:mysql://localhost", "", "");
         }
         catch(Exception e){
             e.printStackTrace();
         }
         return con;
 }}