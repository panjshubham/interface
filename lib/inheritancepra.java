public class inheritancepra {
    

    // parent class
    public double radius;
    public double area(){
        return Math.PI*radius*radius;
    }
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
    public double circumference()
    {
        return perimeter();
    }
}
    //child class started from here
    class Cylinder3 extends Cylinder2

    {
        public double height;
        public double volume()
        {
            return area()*height;
        }
        
    }
    // main class
    public class Cylinder4 {
    public static void main(String[] args) {
        Cylinder3 c = new Cylinder3();
        c.radius=7;
        c.height=10;
        System.out.println(c.volume());


        
    }

    }
    
}
