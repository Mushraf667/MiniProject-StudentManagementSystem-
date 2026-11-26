import java.util.Scanner;
class Demo{
    int TotalMarks;
    double Average;
}
public class Student
{
    public static void main(String[] args) {
        Demo D=new Demo();
        Scanner sc=new Scanner(System.in);
        System.out.println("====STUDENT MANAGEMENT SYSTEM====");
        System.out.println("Enter Student id:");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Student Name:");
        String Name=sc.nextLine();
        System.out.println("Enter Department:");
        String Dept=sc.nextLine();
        System.out.println("Enter Subject1 Marks:");
        int sub1=sc.nextInt();
        System.out.println("Enter Subject2 Marks:");
        int sub2=sc.nextInt();
        System.out.println("Enter Subject3 Marks");
        int sub3=sc.nextInt();
        D.TotalMarks=sub1+sub2+sub3;
        D.Average=D.TotalMarks/3.0;

        System.out.println("====STUDENT REPORT====");
        System.out.println("Student id:"+id);
        System.out.println("Name:"+Name);
        System.out.println("Department:"+Dept);
        System.out.println("Total Marks:"+D.TotalMarks);
        System.out.println("Average:"+D.Average);
        if (D.Average>=90&&D.Average<=100) {
            System.out.println("Grade:A+");
            System.out.println("Result : PASS");
        }
        else if(D.Average>=80){
            System.out.println("Grade:A");
            System.out.println("Result : PASS");
        }
        else if(D.Average>=70){
            System.out.println("Grade:B");
            System.out.println("Result : PASS");
        }
        else if(D.Average>=60){
            System.out.println("Grade:C");
        }
        else if(D.Average>=50) {
            System.out.println("Grade:D");
            System.out.println("Result : PASS");
        }
        else{
            System.out.println("Grade:Fail");
        }
    }
}