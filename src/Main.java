
import dao.StudentDAO;
import model.Student;
import java.util.List;
import java.util.Scanner;

public class  Main{
    public static void main(String []args){
        StudentDAO dao= new StudentDAO();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("/n 1. ADD Student");
            System.out.println("/n 2. VIEW  Student");
            System.out.println("/n 3. UPDATE Student");
            System.out.println("/n 4. DElETE Student");
            System.out.println("/n 5. EXIT Student");
           System.out.println("Choose option");

           int choice=sc.nextInt();

           switch(choice){
               case 1:
                   System.out.println("Name :  ");
                   String name= sc.next();
                   System.out.println(" email :  ");
                   String email= sc.next();
                   System.out.println("course :  ");
                   String course = sc.next();
                   System.out.println("age:  ");
                   int age= sc.nextInt();
                   dao.addStudent(new Student (name, email, course, age));
                   break;

               case 2:
                   List<Student> list= dao.getAllStudent();
                   for(Student s:list){
                       System.out.println(s.getId() + "|"  +s.getName()+"|" + s.getEmail()+"|"
                               + s.getCourse()+"|" + s.getAge() );

                   }
                   break;
               case 3:
                   System.out.println("Enter ID to update");
                   int uid = sc.nextInt();
                   System.out.println("New Name");
                   String uname= sc.next();
                   System.out.println("New Email");
                   String uemail= sc.next();
                   System.out.println("New Crouse");
                   String ucourse= sc.next();
                   System.out.println("New Age");
                   int uage= sc.nextInt();

                   dao.updateStudent(new Student (uid, uname, uemail, ucourse, uage));
                   break;
               case 4:
                   System.out.println("Enter Id to delete");
                   int did= sc.nextInt();
                   dao.deleteStudent(did);
                   break;
               case 5:
                   System.out.println("Thank you !!");
                   System.exit(0);
           }
        }
    }

}