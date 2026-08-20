package hellojava.himaleen;
class Relationallogical
{
    public static void main(String[]rl)
    {
        int a=30,b=49;
        
        //relational operators 
        System.out.println("Realtional Operators");

        System.out.println("a==b : " + (a==b));
        System.out.println("a!=b : " + (a!=b));
        System.out.println("a>b  : " + (a>b));
        System.out.println("a<b  : " + (a<b));
        System.out.println("a>=b : " + (a>=b));
        System.out.println("a<=b : " + (a<=b));
        
        //logical operators
        System.out.println("\nLogical Operators");
        
        System.out.println("(a<b) && (a>b): " +((a<b) && (a>b)));
        System.out.println("(a<b) || (a>b): " +((a<b) || (a>b)));
        System.out.println("!(a==b)       : " +(!(a==b)));
    }
}
