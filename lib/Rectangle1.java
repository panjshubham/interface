
public class Rectangle1 {
    public double length;
    public double breath;
    public double getLength()
    {
        return length;
    }
    public double getBreath()
    {
        return breath;
    }
    public void setLength(double l)
    {
        length=1;
    }
    public void setBreath(double b)
    {
        breath=b;
    }
    public double area()
{
    return length*breath;
}
public double perimeter()
{
    return 2*(length*breath);
}
public boolean isSquare()
{
    if(length==breath)
        return true;
    else
        return false;
}



    public static void main(String[] args) {
        Rectangle1 r=new Rectangle1();
        r.length=10.4;
        r.breath=7.4;
        System.out.println("Area is"+r.area());
        System.out.println("perimeter:"+r.perimeter());
        System.out.println("is it Square:"+r.isSquare());

        
    }
}
