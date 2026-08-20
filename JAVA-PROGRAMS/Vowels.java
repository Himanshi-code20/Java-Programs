package hellojava.himaleen;
import java.util.Scanner;
class Vowels
{
    public static void main(String[]v)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a Character");
        
       char ch = sc.next().charAt(0);
       
       switch(ch)
       {
           case 'a':
               System.out.println("It a vowel");
               break;
           case 'e':
               System.out.println("Its a vowel");
               break;
           case 'i':
               System.out.println("Its a vowel");
               break;
           case 'o':
               System.out.println("Its a vowel");
               break;
           case 'u':
               System.out.println("Its a vowel");
               break;
           default:
               System.out.println("Its a not vowel");
               break;
       }
        
    }
}
