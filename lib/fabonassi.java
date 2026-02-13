import java.util.*;
public class fabonassi {

    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
         System.out.println("Enter a,b & n");
         int a=sc.nextInt();
         int b= sc.nextInt();
         int n= sc.nextInt();
         int c;
         for(int i=0;i<n;i++)
         {
            c=a+b;
            a=b;
            b=c;
            System.out.println(c);
         }
             
         }}
    

