package hellojava.himaleen;
import java.util.Scanner;
 class Scannerinput
 {
     public static void main (String[]i)
     {
         Scanner sc= new Scanner(System.in);
         System.out.println("Enter integer value : ");
         int num1= sc.nextInt();
         System.out.println("Integer number is :" +num1);
        
         System.out.println("Enter float value : ");
         float num2= sc.nextFloat();
         System.out.println("Float number is :"+num2);
         
         System.out.println("Enter double value : ");
         double num3= sc.nextDouble();
         System.out.println("Double number is :"+num3);

         System.out.println("Enter character value : ");
         char value= sc.next().charAt(0);
         System.out.println("Character value is :"+value);
         sc.nextLine();
         
         System.out.println("Enter string value : ");
         String name = sc.nextLine();
         System.out.println("String value is :"+name);
     }
 }

