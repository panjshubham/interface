public class rectangle2 {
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
        length=l;
    }
    public void setBreath(double b)
    {
        breath=b;
    }
    public double area(){
        return length*breath;
    }
    public double perimeter(){
        return 2*(length+breath);
    }
    public boolean isSquare()
    {
        if(length==breath)
            return true;
        else
            return false;`
    }
    


    public static void main(String[] args) {
    rectangle2 r = new rectangle2(); 
    r.length=12.1;
    r.breath=10.2;
    System.out.println("area is:"+r.area());
    System.out.println("perimeter is:"+r.perimeter());
    System.out.println("is isSquare is"+r.isSquare());

    System.out.println("length"+r.getLength());
    System.out.println("breath"+r.getBreath());


} 
    }

