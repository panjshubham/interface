import java.util.*;
public class armstrong {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n=scan.nextInt();
        int sum=0;
        int r;
        int m=n;
        while(n>0)
        {
            r=n%10;
            sum=sum+(r*r*r);
            n=n/10;
        } 
System.out.println(sum);
        
        if(sum == m){
            System.out.println("its a armstrong numbre");
        }
        else{
            System.out.println("it is not armstrong number");
        }
    }

}
