import java.util.*;
public class armstong3 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int sum=0;
        int m=n;
        int r;
        while(n>0){
            r=n%10;
            sum = sum+(r*r*r);
            n=n/10;

        }
        System.out.println(sum);
        if(sum==m){
            System.out.println("it is a armstrong no");
        }
        else{
            System.out.println("it is a non armstrong nop");
        }
    }
}
