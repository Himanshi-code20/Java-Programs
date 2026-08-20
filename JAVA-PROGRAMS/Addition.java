package hellojava.himaleen;
class Addition
{
    public static void main (String []r)
    {
        int a=10;
        int b=20;
        int sum,sub,mul,div,mod;
        
        sum=a+b;
        sub=b-a;
        mul=a*b;
        div=b/a;
        mod=b%a;
        
        System.out.println("value of addition is : " +sum);
        System.out.println("value of subtraction is : " +sub);
        System.out.println("value of multiplication is : " +mul);
        System.out.println("value of division is : " +div);
        System.out.println("value of modulus is : " +mod);
    }
}
