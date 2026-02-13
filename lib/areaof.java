public class areaof {

    static double area(double length,double breath){
         return length*breath;

    }
    static double area(double radius){
        return Math.PI*radius*radius;
        
    }
    static double perimeter(double length,double breath){
        return 2*(length+breath);
    }
    

    public static void main(String[] args) {
        System.out.println(area(3,8));
        System.out.println(area(5));
    }
}

