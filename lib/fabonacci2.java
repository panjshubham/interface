import java.util.*;
public class fabonacci2 {

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Programmer for fabonacci series:");
        System.out.println("Enter the term");
        int n=sc.nextInt();
        int a=0,b=1,c;
        System.out.println(a+","+b+",");
        for(int i=0;i<n;i++){
            c=a+b;
            a=b;
            b=c;
            System.out.print(c);


        }
    }
}
