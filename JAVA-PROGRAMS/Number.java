package hellojava.himaleen;
import java.util.Scanner;
class Number
{
    public static void main(String[]n)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        
        if (num>0){
            System.out.println(num+ " is positive");
        }
        else if (num<0)
        {
            System.out.println(num+ " is negative");

        }
        else
        {
            System.out.println(num+ " is zero");

        }
    }
          
}
