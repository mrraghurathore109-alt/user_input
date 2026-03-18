import java.util.Scanner;
public class practice_question{
   public static void main(String[]args){
      System.out.println("Enter all subject");
      Scanner sc =  new Scanner(System.in);
      
      System.out.println("Enter first subject:");
      int a  = sc.nextInt();

      System.out.println("Enter sec subject:");
      int b = sc.nextInt();

       System.out.println("Enter third subject:");
      int c = sc.nextInt();
      int total = a+b+c;
      double percentage = (total / 300.0) *100;

      System.out.println("Total percentage is :" + percentage);
 
   }
}