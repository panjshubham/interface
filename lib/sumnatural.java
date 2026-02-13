import java.util.*;
public class sumnatural {
    public static void main(String[] args) {
        
    

    Scanner sc = new Scanner (System.in);
    System.out.println("ENter the number:");
    int n=sc.nextInt();
    int sum=0;
    for(int i=1;i<=n;i++){
        
        sum = sum+i;
        System.out.println("sum is :"+sum);

    }

}
}
