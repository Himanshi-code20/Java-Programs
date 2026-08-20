package hellojava.himaleen;
class Methodoverload
{
    void Add(int a, int b)
    {
        int sum=a+b;
        System.out.println("Addition of integers are : "+sum);
    }
    
    void Add(double a,double b)
    {
        double sum =a + b;
        System.out.println("Addition of double are : "+sum);
    }
    public static void main(String[] m)
    {
        Methodoverload add1=new Methodoverload();
        add1.Add(2,3);
        add1.Add(2.7,3.5);
        
    }
}
