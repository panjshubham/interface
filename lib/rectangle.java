public class rectangle {


    public double length;
    public double breath;
    public double area()
    {
        return length*breath;

    }
    public double perimeter ()
    {
        return 2*(length+breath);
    }

    public static void main(String[] args) {
        rectangle r1=new rectangle();

        r1.length=4;
        r1.breath=7;
        System.out.println("area:"+r1.area());
        System.out.println("perimeter is:"+r1.perimeter());
        System.out.println(r1.area());
    }
    }

    

