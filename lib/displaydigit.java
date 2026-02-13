import java.util.*;
public class displaydigit {

    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("ENter the number");
        int n=scan.nextInt();
        
int count=0;
      //  while(n>0){
        //    r = n%10;

        //    n = n/10;


        
     //   System.out.print(r);
        
      // System.out.2345println(n);
while(n>0){
    n= n/10;
    count++;
}
    System.out.println(count);

}
}
