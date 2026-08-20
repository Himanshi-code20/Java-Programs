package hellojava.himaleen;
class Employee
{
    Employee()
    {
        System.out.println("Employee Class Constructor");
    }
}

class HR extends Employee
{
    HR()
    {
      super();
      System.out.println("HR Class Constructor");
    }
}

class Supercons
{
    public static void main(String[]args)
    {
        HR obj = new HR();
    }
}
