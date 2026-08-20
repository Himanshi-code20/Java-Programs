package hellojava.himaleen;
import java.util.Scanner;
class Division
{
    public static void main(String [] s)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter marks for maths ");
         int m1=sc.nextInt();
         System.out.println("Enter marks for hindi ");
         int m2=sc.nextInt();
         System.out.println("Enter marks for science ");
         int m3=sc.nextInt();
         System.out.println("Enter marks for sst ");
         int m4=sc.nextInt();
         
         int total=m1+m2+m3+m4;
         float per=total/ 5.0f;
         System.out.println("Total marks = " +total);
         System.out.println("Percentage = " +per);
          
         if (per >= 75)
         {
             System.out.println("First division");
         }
         else if (per >=60 && per <75)
         {
             System.out.println("Second division");
         }
         else if (per >=50 && per <60)
         {
            System.out.println("Third division");
  
         }
         else if (per >40 && per < 50)
         {
            System.out.println("Pass");
         }
         else 
         {
            System.out.println("Fail");
         }
    }
}

