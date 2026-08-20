package hellojava.himaleen;
import java.util.Scanner;
class Smaller
{
    public static void main(String[] s)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter First number :");
        int n1 = sc.nextInt();
        
        System.out.println("Enter Second number :");
        int n2 = sc.nextInt();
        
        int small=(n1<n2)?n1:n2;
        System.out.println("Smaller Number = " +small);
      
    }
}
