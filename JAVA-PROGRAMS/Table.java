package hellojava.himaleen;
import java.util.Scanner;
class Table
{
    public static void main (String[] m)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int n= sc.nextInt();
        
        for(int i = 1;i<=10;i++)
        {
            System.out.println(n + "x" +i+ "=" +(n*i));
        }
    }
}
