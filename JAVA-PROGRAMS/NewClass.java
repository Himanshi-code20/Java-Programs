package hellojava.himaleen;
class NewClass
{
    int rollno=101;
    String name="Rohini Sharma";
    
    void display()
    {
        System.out.println("Rollno is : "+ rollno);
        System.out.println("Name is : "+ name);
    }
    public static void main(String []c)
    {
        NewClass A=new NewClass();//object creation
        A.display();//method call using object
    }
}
