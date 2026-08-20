package hellojava.himaleen;
import java.util.Scanner;

class Prime
{
    public static void main(String[] p)
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number:");
        
        int num=sc.nextInt();
        int count=0;
         for(int i=1;i<=num;i++)
         {
             if(num%i==0)
             {
                 count++;
             }
         }
         if(count==2)
         {
             System.out.println("Prime  number");
         }
         else {
             System.out.println("Not a prime number");
         }
    }
}
