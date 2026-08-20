package hellojava.himaleen;
import java.util.Scanner;

class Arithmetic
{
    public static void main (String[] ar)
    {
        int choice=1;
        Scanner sc = new Scanner (System.in);
        while(choice!=6)
        {
        System.out.println("Enter First Number:");
        int a= sc.nextInt();
        
        System.out.println("Enter Second Number:");
        int b= sc.nextInt();
        
        
        System.out.println("------------MENU-------------");
       
        System.out.println(" 1. Addition \n 2. Subtraction \n 3. Multiplication \n 4. Division \n 5. Modulus \n 6. Exit ");
       
        System.out.println("Enter Your Choice(number):");
        choice = sc.nextInt();
        System.out.println("Your Selected Choice No. is : " + choice);
        
        switch(choice)
        {
        case 1:
        System.out.println("Addition is :" +(a+b));
        break;
        case 2:
        System.out.println("Subtraction is :" +(a-b));
        break;
        case 3:
        System.out.println("Multiplication is :" +(a*b));
        break;
        case 4:
        System.out.println("Division is : " + (b / a));
        break;
        case 5:
        System.out.println("Modulus is : " + (b % a));
        break;
        case 6:
        System.out.println("Exit!! Program terminated");
        System.exit(0);
        default:
          System.out.println("Invalid choice.please try again"); 
          break;
        } 
       }
    }
}