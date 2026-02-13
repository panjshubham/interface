public class cylinder {

    public double radius;
    public double height;
    public double lidarea(){
        return Math.PI*radius*radius;
    }
    public double totalsurfacearea()
    {
       return 2*lidarea()+circumference()*height;
    }
    public double circumference()
{
    return 2*Math.PI*radius;
}
public double volume()
    {
        return lidarea()*height;
    }
    public static void main(String[] args) {
        cylinder c1=new cylinder();
        c1.radius=1;
        c1.height=2;
        System.out.println("lid area is:"+c1.lidarea());
        System.out.println("total surface area is:"+c1.totalsurfacearea());
        System.out.println("circumferencve is:"+c1.circumference());
        System.out.println("volume is :"+c1.volume());
    }
}
