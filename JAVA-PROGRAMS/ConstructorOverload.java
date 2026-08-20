package hellojava.himaleen;
class Box
{
    float height, depth, width;
    
    Box(float h,float d,float w)
    {
        height=h;
        depth=d;
        width=w;
    }
    
    Box(float l)
    {
        height=l;
        depth=l;
        width=l;
    }
    
    void showVolume()
    {
        float vol=height*depth*width;
        System.out.println("Volume of Box is : " +vol);
    }
    void showArea()
    {
        float area = 2*(height*depth + depth*width + width*height);
        System.out.println("Area of Box is   : " +area);
    }
    
    public static void main(String[]args)
    {
        Box box1=new Box((float)2,(float)3.5,(float)6.7);
        box1.showArea();
        box1.showVolume();
        Box box2=new Box((float)3.8);
        box2.showArea();
        box2.showVolume();
    }
}
