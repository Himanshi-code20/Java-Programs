package hellojava.himaleen;
class Box
{
    int height, depth, width;
    
    Box(int h,int d,int w)
    {
        height=h;
        depth=d;
        width=w;
    }
    
    void SetBox(int h, int d, int w)
    {
        height=h;
        depth=d;
        width=w;
    }
    
    void showVolume()
    {
        int vol=height*depth*width;
        System.out.println("Volume of Box is : " +vol);
    }
    void showArea()
    {
        int Boxarea=2*(height*depth + depth*width + width*height);
        System.out.println("Area of Box is   : " +Boxarea);
    }
    
    public static void main(String[]args)
    {
        Box b1=new Box(23,45,66);
        b1.showVolume();
        b1.showArea();
        b1.SetBox(23,40,55);
        b1.showVolume();
        b1.showArea();
    }
}

