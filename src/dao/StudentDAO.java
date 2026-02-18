package dao;
import db.DBConnection ;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
 public class StudentDAO {
     //Insert
     public void addStudent(Student s){
         String sql= "INSERT INTO student (name, email, course, age) VALUES( ?,?,?,?)";
                 try (Connection con= DBConnection.getConnection();
                 PreparedStatement ps= con.prepareStatement(sql)){
                     ps.setString(1, s.getName());
                     ps.setString(2, s.getEmail());
                     ps.setString (3, s.getCourse());
                     ps.setInt(4, s.getAge());
                     ps.executeUpdate();
                     System.out.println("Student Added sucessfully");
                 }
                 catch(Exception e){
                     e.printStackTrace();
                 }
     }


     //Select all
     public List<Student> getAllStudent (){
         List<Student> list = new ArrayList<>();
         String sql = "SELECT * FROM Student ";

         try(Connection con= DBConnection.getConnection();
         Statement st= con.createStatement();
         ResultSet rs= st.executeQuery(sql))
         {
             while(rs.next()){
                 Student s= new Student(rs.getInt("id") , rs.getString("name"),
                   rs.getString("email"), rs.getString("course") ,
                         rs.getInt("age") );
                 list.add(s);

             }

         }
         catch(Exception e ) {
             e.printStackTrace();
         }
           return list;

     }

     //update
     public void updateStudent(Student s ){
         String sql = "UPDATE student SET name=? , email=? ,course=? , age=? WHERE id=?";

         try(Connection con= DBConnection .getConnection();
         PreparedStatement ps= con.prepareStatement(sql)){
             ps.setString(1, s.getName());
             ps.setString(2, s.getEmail());
             ps.setString(3, s.getCourse());
             ps.setInt(4, s.getAge());
             ps.setInt(5, s.getId());
             ps.executeUpdate();
             System.out.println("student update sucessfully ");

         }
         catch(Exception e){
             e.printStackTrace();

         }
     }

     //delete
     public void deleteStudent(int id){
         String sql = "DELETE FROM student WHERE id=?";

         try(Connection con= DBConnection.getConnection();
           PreparedStatement ps= con.prepareStatement(sql)){
              ps.setInt(1, id);
              ps.executeUpdate();
              System.out.println("Student deleted successfully");

         }
         catch(Exception e){
             e.printStackTrace();

         }
     }
 }