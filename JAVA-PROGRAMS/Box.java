package hellojava.himaleen;
class Box
{
    long height;
    long depth;
    long width;
    void Setbox(long h,long d,long w){
        height =h;
        System.out.println("height accessed with box2 =" +height);
        depth=d;
        System.out.println("depth accessed with box2 =" +depth);
        width=w;
        System.out.println("width accessed with box2 =" +width);
    }
    long VolumeBox(){
        long volume =height * depth * width;
        System.out.println("volume="+volume);
        return volume;
    }
    public static void main (String[]a){
    Box box1=new Box();
    Box box2=new Box();
    box1.height=10;
    System.out.println("height accessed with box1 ="+box1.height);
    box1.depth=23;
    System.out.println("depth accessed with box1 ="+box1.depth);
    box1.width=46;
    System.out.println("widthaccessed with box1 ="+box1.width);
    box2.Setbox(23,45,76);
    box2.VolumeBox();
    }
}
