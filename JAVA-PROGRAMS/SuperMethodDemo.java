package hellojava.himaleen;
class Student
{
    void message()
    {
        System.out.println("Good Morning Ma'am");
    }
}

class Faculty extends Student
{
    @Override
    void message()
    {
        System.out.println("Good Morning Students");
    }
     void display()
     {
         super.message();
         message();
     }
}

class SuperMethodDemo
{
    public static void main(String [] args)
    {
        Faculty s = new Faculty();
        s.display();
    }
}
