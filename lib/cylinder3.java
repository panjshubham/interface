public class cylinder3 {
    public double radius;
    public double height ;
    public  double getRadius()
    {
        return radius;
    }
    public double getHeight(){
        return height;
    }
    public void setradius(double r){
         radius=r;
    }
    public void Setheight(double h)
    {
        height=h;
    }
    public void setdiamention(int r,int h)
{
    radius=r;height=h;
    }
    
    public double lidarea()
    {
        return Math.PI*radius*radius;
    }
    public double volume()
    {
        return lidarea*height;
    }

    public static void main(String[] args) {
        cylinder3 c=new cylinder3();
       c.radius=2.6;
       c.height=6.5;
       System.out.println("area is :"+c.lidarea());
       System.out.println("voulume is "+c.volume());
        
        
    }
    
}
